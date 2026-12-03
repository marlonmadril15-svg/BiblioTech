package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import Modelo.Libro;
import Modelo.Prestamo;
import Modelo.Socio;
import Vista.PanelPrestamos;

/**
 * Controla la pantalla de préstamos: prestar un libro a un socio y registrar la devolución con su multa.
 */
public class PrestamoControlador implements ActionListener {

	public static final String ARCHIVO = "datos/prestamos.txt";
	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	private PanelPrestamos vista;
	private ArrayList<Prestamo> prestamos = new ArrayList<>();
	private ArrayList<Socio> socios;
	private LibroControlador libroControlador;

	public PrestamoControlador(PanelPrestamos vista, ArrayList<Socio> socios, LibroControlador libroControlador) {
		this.vista = vista;
		this.socios = socios;
		this.libroControlador = libroControlador;
		vista.btnPrestar.addActionListener(this);
		vista.btnDevolver.addActionListener(this);
		vista.btnMostrarTodos.addActionListener(this);
		vista.txtFechaDevolucion.setText(LocalDate.now().format(FORMATO));

		cargar();
		Generico.llenarTabla(vista.modeloTabla, prestamos);
	}

	/** Lee el archivo y llena el ArrayList de préstamos. */
	private void cargar() {
		for (String linea : Generico.leerArchivo(ARCHIVO)) {
			Generico.agregar(prestamos, Prestamo.desdeLinea(linea));
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.btnPrestar) {
			prestar();
		} else if (e.getSource() == vista.btnDevolver) {
			devolver();
		} else if (e.getSource() == vista.btnMostrarTodos) {
			Generico.llenarTabla(vista.modeloTabla, prestamos);
		}
	}

	/** Cuenta cuántos préstamos sin devolver tiene un socio. */
	private int contarActivos(String cedula) {
		int contador = 0;
		for (Prestamo p : prestamos) {
			if (p.getCedulaSocio().equals(cedula) && p.estaActivo()) {
				contador++;
			}
		}
		return contador;
	}

	private void prestar() {
		String cedula = vista.txtCedula.getText().trim();
		String isbn = vista.txtIsbn.getText().trim();
		ArrayList<Libro> libros = libroControlador.getLibros();

		if (!Generico.validar(cedula, Regex.CEDULA) || !Generico.validar(isbn, Regex.ISBN)) {
			JOptionPane.showMessageDialog(null, "Escriba una cédula de 10 dígitos y un ISBN de 10 o 13 dígitos.");
			return;
		}
		Socio socio = Generico.buscar(socios, cedula);
		if (socio == null) {
			JOptionPane.showMessageDialog(null, "No existe un socio con la cédula " + cedula);
			return;
		}
		Libro libro = Generico.buscar(libros, isbn);
		if (libro == null) {
			JOptionPane.showMessageDialog(null, "No existe un libro con el ISBN " + isbn);
			return;
		}
		if (libro.getEjemplares() == 0) {
			JOptionPane.showMessageDialog(null, "No hay ejemplares disponibles de \"" + libro.getTitulo() + "\". Todos están prestados.");
			return;
		}
		if (contarActivos(cedula) >= Prestamo.MAX_PRESTAMOS) {
			JOptionPane.showMessageDialog(null, "El socio ya tiene " + Prestamo.MAX_PRESTAMOS + " préstamos activos. Debe devolver uno primero.");
			return;
		}

		String codigo = String.format("P%03d", prestamos.size() + 1);
		Prestamo prestamo = new Prestamo(codigo, cedula, isbn, LocalDate.now());
		Generico.agregar(prestamos, prestamo);
		Generico.guardarArchivo(prestamos, ARCHIVO);

		libro.setEjemplares(libro.getEjemplares() - 1);
		libroControlador.guardarYMostrar();

		Generico.llenarTabla(vista.modeloTabla, prestamos);
		vista.limpiar();
		JOptionPane.showMessageDialog(null, "Préstamo " + codigo + " registrado: \"" + libro.getTitulo() + "\" para "
				+ socio.getNombreCompleto() + ".\nDebe devolverlo hasta el " + prestamo.getFechaLimite().format(FORMATO) + ".");
	}

	private void devolver() {
		int fila = vista.tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(null, "Seleccione un préstamo de la tabla.");
			return;
		}
		Prestamo prestamo = Generico.buscar(prestamos, vista.modeloTabla.getValueAt(fila, 0).toString());
		if (!prestamo.estaActivo()) {
			JOptionPane.showMessageDialog(null, "Ese préstamo ya fue devuelto.");
			return;
		}

		LocalDate fechaDevolucion;
		try {
			fechaDevolucion = LocalDate.parse(vista.txtFechaDevolucion.getText().trim(), FORMATO);
		} catch (DateTimeParseException ex) {
			JOptionPane.showMessageDialog(null, "Escriba la fecha de devolución como dd/mm/aaaa.");
			return;
		}
		if (fechaDevolucion.isBefore(prestamo.getFechaPrestamo())) {
			JOptionPane.showMessageDialog(null, "La fecha de devolución no puede ser antes de la fecha del préstamo.");
			return;
		}

		double multa = prestamo.calcularMulta(fechaDevolucion);
		prestamo.devolver(multa);
		Generico.guardarArchivo(prestamos, ARCHIVO);

		Libro libro = Generico.buscar(libroControlador.getLibros(), prestamo.getIsbn());
		if (libro != null) {
			libro.setEjemplares(libro.getEjemplares() + 1);
			libroControlador.guardarYMostrar();
		}

		Generico.llenarTabla(vista.modeloTabla, prestamos);
		if (multa == 0) {
			JOptionPane.showMessageDialog(null, "Libro devuelto a tiempo. Sin multa.");
		} else {
			long dias = fechaDevolucion.toEpochDay() - prestamo.getFechaLimite().toEpochDay();
			JOptionPane.showMessageDialog(null, "Libro devuelto con " + dias + " días de retraso.\nMulta: $"
					+ String.format("%.2f", multa) + " (" + Prestamo.MULTA_POR_DIA + " por día).");
		}
	}
}
