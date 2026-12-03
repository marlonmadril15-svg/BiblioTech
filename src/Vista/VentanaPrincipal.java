package Vista;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class VentanaPrincipal extends JFrame {

	public PanelSocios panelSocios = new PanelSocios();
	public PanelLibros panelLibros = new PanelLibros();
	public PanelUsuarios panelUsuarios = new PanelUsuarios();
	public PanelPrestamos panelPrestamos = new PanelPrestamos();
	public JTabbedPane pestanas = new JTabbedPane();
	public JLabel lblUsuario = new JLabel();
	public JButton btnCerrarSesion = new JButton("Cerrar sesión");

	public VentanaPrincipal() {
		setTitle("BiblioTech - Sistema de Biblioteca");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(950, 600);
		setLocationRelativeTo(null);

		JPanel arriba = new JPanel(new BorderLayout());
		arriba.add(lblUsuario, BorderLayout.WEST);
		arriba.add(btnCerrarSesion, BorderLayout.EAST);

		pestanas.addTab("Socios", panelSocios);
		pestanas.addTab("Libros", panelLibros);
		pestanas.addTab("Préstamos", panelPrestamos);
		pestanas.addTab("Usuarios", panelUsuarios);

		setLayout(new BorderLayout());
		add(arriba, BorderLayout.NORTH);
		add(pestanas, BorderLayout.CENTER);
	}
}
