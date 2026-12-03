package Vista;
// Vista: pantalla de registro de socios - Lisbeth Calvachi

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

public class PanelSocios extends JPanel {

	public String[] tipos = { "ESTUDIANTE", "DOCENTE", "VECINO" };
	public String[] columnas = { "Cédula", "Nombres", "Apellidos", "Correo", "Teléfono", "Tipo" };

	public JTextField txtCedula = new JTextField();
	public JTextField txtNombres = new JTextField();
	public JTextField txtApellidos = new JTextField();
	public JTextField txtCorreo = new JTextField();
	public JTextField txtTelefono = new JTextField();
	public JComboBox<String> cmbTipo = new JComboBox<>(tipos);
	public JTextField txtBuscar = new JTextField(15);

	public JButton btnGuardar = new JButton("Guardar");
	public JButton btnEliminar = new JButton("Eliminar");
	public JButton btnLimpiar = new JButton("Limpiar");
	public JButton btnBuscar = new JButton("Buscar");
	public JButton btnMostrarTodos = new JButton("Mostrar todos");

	public DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);
	public JTable tabla = new JTable(modeloTabla);

	public PanelSocios() {
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel formulario = new JPanel(new GridLayout(3, 4, 8, 8));
		formulario.add(new JLabel("Cédula:"));
		formulario.add(txtCedula);
		formulario.add(new JLabel("Tipo:"));
		formulario.add(cmbTipo);
		formulario.add(new JLabel("Nombres:"));
		formulario.add(txtNombres);
		formulario.add(new JLabel("Apellidos:"));
		formulario.add(txtApellidos);
		formulario.add(new JLabel("Correo:"));
		formulario.add(txtCorreo);
		formulario.add(new JLabel("Teléfono:"));
		formulario.add(txtTelefono);

		JPanel botones = new JPanel();
		botones.add(btnGuardar);
		botones.add(btnEliminar);
		botones.add(btnLimpiar);
		botones.add(new JLabel("   Buscar (cédula o nombre):"));
		botones.add(txtBuscar);
		botones.add(btnBuscar);
		botones.add(btnMostrarTodos);

		JPanel arriba = new JPanel(new BorderLayout());
		arriba.add(formulario, BorderLayout.CENTER);
		arriba.add(botones, BorderLayout.SOUTH);

		tabla.setDefaultEditor(Object.class, null); // la tabla solo se ve, no se edita a mano

		add(arriba, BorderLayout.NORTH);
		add(new JScrollPane(tabla), BorderLayout.CENTER);
	}

	public void limpiar() {
		txtCedula.setText("");
		txtNombres.setText("");
		txtApellidos.setText("");
		txtCorreo.setText("");
		txtTelefono.setText("");
		cmbTipo.setSelectedIndex(0);
	}
}
