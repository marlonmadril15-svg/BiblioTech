package Control;
// Control: login con 3 intentos y roles - Marlon Madril

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import Modelo.Usuario;
import Vista.VentanaLogin;
import Vista.VentanaPrincipal;

public class LoginControlador implements ActionListener {

	public static final String ARCHIVO = "datos/usuarios.txt";

	private VentanaLogin vista;
	private ArrayList<Usuario> usuarios = new ArrayList<>();
	private int intentos = 0;

	public LoginControlador() {
		cargarUsuarios();
		vista = new VentanaLogin();
		vista.btnIngresar.addActionListener(this);
		vista.btnSalir.addActionListener(this);
		vista.setVisible(true);
	}

	private void cargarUsuarios() {
		usuarios.clear();
		for (String linea : Generico.leerArchivo(ARCHIVO)) {
			Generico.agregar(usuarios, Usuario.desdeLinea(linea));
		}
		if (usuarios.isEmpty()) {
			Generico.agregar(usuarios, new Usuario("admin", "Admin123*", "ADMINISTRADOR", "0000000000", "Administrador",
					"General", "admin@bibliotech.com"));
			Generico.guardarArchivo(usuarios, ARCHIVO);
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == vista.btnSalir) {
			System.exit(0);
		}
		if (e.getSource() == vista.btnIngresar) {
			ingresar();
		}
	}

	private void ingresar() {
		String nombreUsuario = vista.txtUsuario.getText().trim();
		char[] letras = vista.txtClave.getPassword();
		String clave = new String(letras);

		Usuario usuario = Generico.buscar(usuarios, nombreUsuario);

		if (usuario == null || !usuario.claveCorrecta(clave)) {
			intentos++;
			if (intentos >= 3) {
				JOptionPane.showMessageDialog(null, "Superó los 3 intentos. El sistema se cerrará.");
				System.exit(0);
			}
			JOptionPane.showMessageDialog(null, "Credenciales incorrectas. Intentos restantes: " + (3 - intentos));
			vista.txtClave.setText("");
			return;
		}

		vista.dispose();
		abrirVentanaPrincipal(usuario);
	}

	private void abrirVentanaPrincipal(Usuario usuario) {
		VentanaPrincipal principal = new VentanaPrincipal();
		principal.lblUsuario.setText("  " + usuario.getNombreCompleto() + " (" + usuario.getRol() + ")");

		SocioControlador socioControlador = new SocioControlador(principal.panelSocios);
		LibroControlador libroControlador = new LibroControlador(principal.panelLibros);
		new PrestamoControlador(principal.panelPrestamos, socioControlador.getSocios(), libroControlador);

		if (usuario.esAdministrador()) {
			new UsuarioControlador(principal.panelUsuarios, usuarios, usuario);
		} else {
			principal.pestanas.remove(principal.panelUsuarios);
			principal.panelLibros.btnGuardar.setEnabled(false);
			principal.panelLibros.btnEliminar.setEnabled(false);
			principal.panelSocios.btnEliminar.setEnabled(false);
		}

		principal.btnCerrarSesion.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				principal.dispose();
				new LoginControlador();
			}
		});
		principal.setVisible(true);
	}
}
