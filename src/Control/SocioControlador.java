package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import Modelo.Socio;
import Vista.PanelSocios;

public class SocioControlador implements ActionListener {

	public static final String ARCHIVO = "datos/socios.txt";

	private PanelSocios vista;
	private ArrayList<Socio> socios = new ArrayList<>();

	public SocioControlador(PanelSocios vista) {
		this.vista = vista;
		vista.btnGuardar.addActionListener(this);
		vista.btnEliminar.addActionListener(this);
		vista.btnLimpiar.addActionListener(this);
		vista.btnBuscar.addActionListener(this);
		vista.btnMostrarTodos.addActionListener(this);

		cargar();
		Generico.llenarTabla(vista.modeloTabla, socios);
	}

	private void cargar() {
		for (String linea : Generico.leerArchivo(ARCHIVO)) {
			Generico.agregar(socios, Socio.desdeLinea(linea));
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
			Generico.llenarTabla(vista.modeloTabla, socios);
		}
	}

	private void guardar() {
		String cedula = vista.txtCedula.getText().trim();
		String nombres = vista.txtNombres.getText().trim();
		String apellidos = vista.txtApellidos.getText().trim();
		String correo = vista.txtCorreo.getText().trim();
		String telefono = vista.txtTelefono.getText().trim();
		String tipo = (String) vista.cmbTipo.getSelectedItem();

		if (!Generico.validar(cedula, Regex.CEDULA)) {
			JOptionPane.showMessageDialog(null, "La cédula debe tener 10 dígitos.");
			return;
		}
		if (!Generico.validar(nombres, Regex.NOMBRE)) {
			JOptionPane.showMessageDialog(null, "Nombres inválidos: uno o dos nombres, con mayúscula inicial.");
			return;
		}
		if (!Generico.validar(apellidos, Regex.NOMBRE)) {
			JOptionPane.showMessageDialog(null, "Apellidos inválidos: uno o dos apellidos, con mayúscula inicial.");
			return;
		}
		if (!Generico.validar(correo, Regex.CORREO)) {
			JOptionPane.showMessageDialog(null, "Correo inválido.");
			return;
		}
		if (!Generico.validar(telefono, Regex.CELULAR)) {
			JOptionPane.showMessageDialog(null, "El celular debe empezar con 09 y tener 10 dígitos.");
			return;
		}
		if (Generico.buscar(socios, cedula) != null) {
			JOptionPane.showMessageDialog(null, "Ya existe un socio con la cédula " + cedula);
			return;
		}

		Generico.agregar(socios, new Socio(cedula, nombres, apellidos, correo, telefono, tipo));
		Generico.guardarArchivo(socios, ARCHIVO);
		Generico.llenarTabla(vista.modeloTabla, socios);
		vista.limpiar();
		JOptionPane.showMessageDialog(null, "Socio registrado correctamente.");
	}

	private void eliminar() {
		int fila = vista.tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(null, "Seleccione un socio de la tabla.");
			return;
		}
		String cedula = vista.modeloTabla.getValueAt(fila, 0).toString();
		int respuesta = JOptionPane.showConfirmDialog(null, "¿Eliminar al socio " + cedula + "?");
		if (respuesta == JOptionPane.YES_OPTION) {
			Generico.eliminar(socios, cedula);
			Generico.guardarArchivo(socios, ARCHIVO);
			Generico.llenarTabla(vista.modeloTabla, socios);
		}
	}

	private void buscar() {
		String texto = vista.txtBuscar.getText().trim().toLowerCase();
		ArrayList<Socio> resultado = new ArrayList<>();
		for (Socio s : socios) {
			if (s.getCedula().contains(texto) || s.getNombreCompleto().toLowerCase().contains(texto)) {
				resultado.add(s);
			}
		}
		Generico.llenarTabla(vista.modeloTabla, resultado);
		if (resultado.isEmpty()) {
			JOptionPane.showMessageDialog(null, "No se encontraron socios.");
		}
	}

	/** Devuelve la lista de socios (la usa el control de préstamos). */
	public ArrayList<Socio> getSocios() {
		return socios;
	}
}
