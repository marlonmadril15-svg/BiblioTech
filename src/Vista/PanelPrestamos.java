package Vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Pantalla de préstamos y devoluciones. Solo dibuja.
 */
public class PanelPrestamos extends JPanel {

	public String[] columnas = { "Código", "Cédula socio", "ISBN", "Fecha préstamo", "Devolver hasta", "Estado",
			"Multa" };

	public JTextField txtCedula = new JTextField();
	public JTextField txtIsbn = new JTextField();
	public JTextField txtFechaDevolucion = new JTextField();

	public JButton btnPrestar = new JButton("Prestar");
	public JButton btnDevolver = new JButton("Devolver seleccionado");
	public JButton btnMostrarTodos = new JButton("Mostrar todos");

	public DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);
	public JTable tabla = new JTable(modeloTabla);

	public PanelPrestamos() {
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
		formulario.add(new JLabel("Cédula del socio:"));
		formulario.add(txtCedula);
		formulario.add(new JLabel("ISBN del libro:"));
		formulario.add(txtIsbn);
		formulario.add(new JLabel("Fecha de devolución (dd/mm/aaaa):"));
		formulario.add(txtFechaDevolucion);

		JPanel botones = new JPanel();
		botones.add(btnPrestar);
		botones.add(btnDevolver);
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
		txtIsbn.setText("");
	}
}
