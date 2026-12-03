package Vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class PanelUsuarios extends JPanel {

	public String[] roles = { "BIBLIOTECARIO", "ADMINISTRADOR" };
	public String[] columnas = { "Usuario", "Rol", "Cédula", "Nombres", "Apellidos", "Correo" };

	public JTextField txtUsuario = new JTextField();
	public JTextField txtClave = new JTextField();
	public JComboBox<String> cmbRol = new JComboBox<>(roles);
	public JTextField txtCedula = new JTextField();
	public JTextField txtNombres = new JTextField();
	public JTextField txtApellidos = new JTextField();
	public JTextField txtCorreo = new JTextField();

	public JButton btnGuardar = new JButton("Guardar");
	public JButton btnEliminar = new JButton("Eliminar");
	public JButton btnLimpiar = new JButton("Limpiar");

	public DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);
	public JTable tabla = new JTable(modeloTabla);

	public PanelUsuarios() {
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel formulario = new JPanel(new GridLayout(4, 4, 8, 8));
		formulario.add(new JLabel("Usuario:"));
		formulario.add(txtUsuario);
		formulario.add(new JLabel("Contraseña:"));
		formulario.add(txtClave);
		formulario.add(new JLabel("Cédula:"));
		formulario.add(txtCedula);
		formulario.add(new JLabel("Rol:"));
		formulario.add(cmbRol);
		formulario.add(new JLabel("Nombres:"));
		formulario.add(txtNombres);
		formulario.add(new JLabel("Apellidos:"));
		formulario.add(txtApellidos);
		formulario.add(new JLabel("Correo:"));
		formulario.add(txtCorreo);

		JPanel botones = new JPanel();
		botones.add(btnGuardar);
		botones.add(btnEliminar);
		botones.add(btnLimpiar);

		JPanel arriba = new JPanel(new BorderLayout());
		arriba.add(formulario, BorderLayout.CENTER);
		arriba.add(botones, BorderLayout.SOUTH);

		tabla.setDefaultEditor(Object.class, null); // la tabla solo se ve, no se edita a mano

		add(arriba, BorderLayout.NORTH);
		add(new JScrollPane(tabla), BorderLayout.CENTER);
	}

	public void limpiar() {
		txtUsuario.setText("");
		txtClave.setText("");
		cmbRol.setSelectedIndex(0);
		txtCedula.setText("");
		txtNombres.setText("");
		txtApellidos.setText("");
		txtCorreo.setText("");
	}
}
