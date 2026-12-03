package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import Modelo.Libro;
import Vista.PanelLibros;

public class LibroControlador implements ActionListener {

	public static final String ARCHIVO = "datos/libros.txt";

	private PanelLibros vista;
	private ArrayList<Libro> libros = new ArrayList<>();

	public LibroControlador(PanelLibros vista) {
		this.vista = vista;
		vista.btnGuardar.addActionListener(this);
		vista.btnEliminar.addActionListener(this);
		vista.btnLimpiar.addActionListener(this);
		vista.btnBuscar.addActionListener(this);
		vista.btnMostrarTodos.addActionListener(this);

		cargar();
		Generico.llenarTabla(vista.modeloTabla, libros);
	}

	private void cargar() {
		for (String linea : Generico.leerArchivo(ARCHIVO)) {
			Generico.agregar(libros, Libro.desdeLinea(linea));
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.btnGuardar) {
			guardar();
		} else if (e.getSource() == vista.btnEliminar) {
			eliminar();
		} else if (e.getSource() == vista.btnLimpiar) {
			vista.limpiar();
		} else if (e.getSource() == vista.btnBuscar) {
			buscar();
		} else if (e.getSource() == vista.btnMostrarTodos) {
			Generico.llenarTabla(vista.modeloTabla, libros);
		}
	}

	private void guardar() {
		String isbn = vista.txtIsbn.getText().trim();
		String titulo = vista.txtTitulo.getText().trim();
		String autor = vista.txtAutor.getText().trim();
		String categoria = (String) vista.cmbCategoria.getSelectedItem();
		String anio = vista.txtAnio.getText().trim();
		String ejemplares = vista.txtEjemplares.getText().trim();

		if (!Generico.validar(isbn, Regex.ISBN)) {
			JOptionPane.showMessageDialog(null, "El ISBN debe tener 10 o 13 dígitos.");
			return;
		}
		if (titulo.isEmpty() || titulo.contains(";")) {
			JOptionPane.showMessageDialog(null, "Escriba el título (sin punto y coma).");
			return;
		}
		if (!Generico.validar(autor, Regex.AUTOR)) {
			JOptionPane.showMessageDialog(null, "Autor inválido (solo letras).");
			return;
		}
		if (!Generico.validar(anio, Regex.ANIO)) {
			JOptionPane.showMessageDialog(null, "El año debe tener 4 dígitos.");
			return;
		}
		if (!Generico.validar(ejemplares, Regex.NUMERO)) {
			JOptionPane.showMessageDialog(null, "Ejemplares debe ser un número mayor a 0.");
			return;
		}
		if (Generico.buscar(libros, isbn) != null) {
			JOptionPane.showMessageDialog(null, "Ya existe un libro con el ISBN " + isbn);
			return;
		}

		Libro libro = new Libro(isbn, titulo, autor, categoria, Integer.parseInt(anio), Integer.parseInt(ejemplares));
		Generico.agregar(libros, libro);
		Generico.guardarArchivo(libros, ARCHIVO);
		Generico.llenarTabla(vista.modeloTabla, libros);
		vista.limpiar();
		JOptionPane.showMessageDialog(null, "Libro registrado correctamente.");
	}

	private void eliminar() {
		int fila = vista.tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(null, "Seleccione un libro de la tabla.");
			return;
		}
		String isbn = vista.modeloTabla.getValueAt(fila, 0).toString();
		int respuesta = JOptionPane.showConfirmDialog(null, "¿Eliminar el libro " + isbn + "?");
		if (respuesta == JOptionPane.YES_OPTION) {
			Generico.eliminar(libros, isbn);
			Generico.guardarArchivo(libros, ARCHIVO);
			Generico.llenarTabla(vista.modeloTabla, libros);
		}
	}

	private void buscar() {
		String texto = vista.txtBuscar.getText().trim().toLowerCase();
		String criterio = (String) vista.cmbCriterio.getSelectedItem();
		ArrayList<Libro> resultado = new ArrayList<>();

		for (Libro l : libros) {
			String campo;
			if (criterio.equals("Autor")) {
				campo = l.getAutor();
			} else if (criterio.equals("Categoría")) {
				campo = l.getCategoria();
			} else {
				campo = l.getTitulo();
			}
			if (campo.toLowerCase().contains(texto)) {
				resultado.add(l);
			}
		}

		Generico.llenarTabla(vista.modeloTabla, resultado);
		if (resultado.isEmpty()) {
			JOptionPane.showMessageDialog(null, "No se encontraron libros.");
		}
	}

	/** Devuelve la lista de libros (la usa el control de préstamos). */
	public ArrayList<Libro> getLibros() {
		return libros;
	}

	/** Guarda los libros en el archivo y actualiza la tabla (se usa al prestar o devolver). */
	public void guardarYMostrar() {
		Generico.guardarArchivo(libros, ARCHIVO);
		Generico.llenarTabla(vista.modeloTabla, libros);
	}
}
