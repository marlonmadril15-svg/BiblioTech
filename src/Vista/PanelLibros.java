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

public class PanelLibros extends JPanel {

	public String[] categorias = { "Literatura", "Ciencias", "Historia", "Tecnología", "Infantil", "Otros" };
	public String[] criterios = { "Título", "Autor", "Categoría" };
	public String[] columnas = { "ISBN", "Título", "Autor", "Categoría", "Año", "Ejemplares" };

	public JTextField txtIsbn = new JTextField();
	public JTextField txtTitulo = new JTextField();
	public JTextField txtAutor = new JTextField();
	public JComboBox<String> cmbCategoria = new JComboBox<>(categorias);
	public JTextField txtAnio = new JTextField();
	public JTextField txtEjemplares = new JTextField();
	public JComboBox<String> cmbCriterio = new JComboBox<>(criterios);
	public JTextField txtBuscar = new JTextField(15);

	public JButton btnGuardar = new JButton("Guardar");
	public JButton btnEliminar = new JButton("Eliminar");
	public JButton btnLimpiar = new JButton("Limpiar");
	public JButton btnBuscar = new JButton("Buscar");
	public JButton btnMostrarTodos = new JButton("Mostrar todos");

	public DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);
	public JTable tabla = new JTable(modeloTabla);

	public PanelLibros() {
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel formulario = new JPanel(new GridLayout(3, 4, 8, 8));
		formulario.add(new JLabel("ISBN:"));
		formulario.add(txtIsbn);
		formulario.add(new JLabel("Categoría:"));
		formulario.add(cmbCategoria);
		formulario.add(new JLabel("Título:"));
		formulario.add(txtTitulo);
		formulario.add(new JLabel("Autor:"));
		formulario.add(txtAutor);
		formulario.add(new JLabel("Año:"));
		formulario.add(txtAnio);
		formulario.add(new JLabel("Ejemplares:"));
		formulario.add(txtEjemplares);

		JPanel botones = new JPanel();
		botones.add(btnGuardar);
		botones.add(btnEliminar);
		botones.add(btnLimpiar);
		botones.add(new JLabel("   Buscar por:"));
		botones.add(cmbCriterio);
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
		txtIsbn.setText("");
		txtTitulo.setText("");
		txtAutor.setText("");
		cmbCategoria.setSelectedIndex(0);
		txtAnio.setText("");
		txtEjemplares.setText("");
	}
}
