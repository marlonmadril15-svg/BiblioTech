package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import Modelo.Usuario;
import Vista.PanelUsuarios;

public class UsuarioControlador implements ActionListener {

	private PanelUsuarios vista;
	private ArrayList<Usuario> usuarios;
	private Usuario usuarioActual;

	public UsuarioControlador(PanelUsuarios vista, ArrayList<Usuario> usuarios, Usuario usuarioActual) {
		this.vista = vista;
		this.usuarios = usuarios;
		this.usuarioActual = usuarioActual;
		vista.btnGuardar.addActionListener(this);
		vista.btnEliminar.addActionListener(this);
		vista.btnLimpiar.addActionListener(this);
		Generico.llenarTabla(vista.modeloTabla, usuarios);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.btnGuardar) {
			guardar();
		} else if (e.getSource() == vista.btnEliminar) {
			eliminar();
		} else if (e.getSource() == vista.btnLimpiar) {
			vista.limpiar();
		}
	}

	private void guardar() {
		String usuario = vista.txtUsuario.getText().trim();
		String clave = vista.txtClave.getText().trim();
		String rol = (String) vista.cmbRol.getSelectedItem();
		String cedula = vista.txtCedula.getText().trim();
		String nombres = vista.txtNombres.getText().trim();
		String apellidos = vista.txtApellidos.getText().trim();
		String correo = vista.txtCorreo.getText().trim();

		if (!Generico.validar(usuario, Regex.USUARIO)) {
			JOptionPane.showMessageDialog(null, "El usuario debe tener de 4 a 20 letras o números.");
			return;
		}
		if (!Generico.validar(clave, Regex.CLAVE)) {
			JOptionPane.showMessageDialog(null,
					"La contraseña debe tener mínimo 8 caracteres, con mayúscula, minúscula, número y símbolo.");
			return;
		}
		if (!Generico.validar(cedula, Regex.CEDULA)) {
			JOptionPane.showMessageDialog(null, "La cédula debe tener 10 dígitos.");
			return;
		}
		if (!Generico.validar(nombres, Regex.NOMBRE) || !Generico.validar(apellidos, Regex.NOMBRE)) {
			JOptionPane.showMessageDialog(null, "Nombres o apellidos inválidos (con mayúscula inicial).");
			return;
		}
		if (!Generico.validar(correo, Regex.CORREO)) {
			JOptionPane.showMessageDialog(null, "Correo inválido.");
			return;
		}
		if (Generico.buscar(usuarios, usuario) != null) {
			JOptionPane.showMessageDialog(null, "Ya existe el usuario " + usuario);
			return;
		}

		Generico.agregar(usuarios, new Usuario(usuario, clave, rol, cedula, nombres, apellidos, correo));
		Generico.guardarArchivo(usuarios, LoginControlador.ARCHIVO);
		Generico.llenarTabla(vista.modeloTabla, usuarios);
		vista.limpiar();
		JOptionPane.showMessageDialog(null, "Usuario creado correctamente.");
	}

	private void eliminar() {
		int fila = vista.tabla.getSelectedRow();
		if (fila == -1) {
			JOptionPane.showMessageDialog(null, "Seleccione un usuario de la tabla.");
			return;
		}
		String usuario = vista.modeloTabla.getValueAt(fila, 0).toString();
		if (usuario.equals(usuarioActual.getUsuario())) {
			JOptionPane.showMessageDialog(null, "No puede eliminar el usuario con el que inició sesión.");
			return;
		}
		int respuesta = JOptionPane.showConfirmDialog(null, "¿Eliminar al usuario " + usuario + "?");
		if (respuesta == JOptionPane.YES_OPTION) {
			Generico.eliminar(usuarios, usuario);
			Generico.guardarArchivo(usuarios, LoginControlador.ARCHIVO);
			Generico.llenarTabla(vista.modeloTabla, usuarios);
		}
	}
}
