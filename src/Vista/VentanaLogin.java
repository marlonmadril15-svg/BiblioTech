package Vista;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
public class VentanaLogin extends JFrame {

	public JTextField txtUsuario = new JTextField(15);
	public JPasswordField txtClave = new JPasswordField(15);
	public JButton btnIngresar = new JButton("Ingresar");
	public JButton btnSalir = new JButton("Salir");

	public VentanaLogin() {
		setTitle("BiblioTech - Iniciar sesión");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(360, 230);
		setLocationRelativeTo(null);
		setResizable(false);

		JLabel titulo = new JLabel("BiblioTech", SwingConstants.CENTER);
		titulo.setFont(new Font("SansSerif", Font.BOLD, 24));

		JPanel formulario = new JPanel(new GridLayout(2, 2, 8, 8));
		formulario.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
		formulario.add(new JLabel("Usuario:"));
		formulario.add(txtUsuario);
		formulario.add(new JLabel("Contraseña:"));
		formulario.add(txtClave);

		JPanel botones = new JPanel();
		botones.add(btnIngresar);
		botones.add(btnSalir);

		setLayout(new BorderLayout());
		add(titulo, BorderLayout.NORTH);
		add(formulario, BorderLayout.CENTER);
		add(botones, BorderLayout.SOUTH);
		getRootPane().setDefaultButton(btnIngresar);
	}
}
