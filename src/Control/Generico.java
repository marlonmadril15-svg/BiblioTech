package Control;
// Control: metodos genericos usados por todos los controladores - Steven Ortiz

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.table.DefaultTableModel;

import Modelo.Registrable;

public class Generico {

	public static <T> boolean validar(T dato, String regex) {
		Pattern patron = Pattern.compile(regex);
		Matcher matcher = patron.matcher(String.valueOf(dato));
		return matcher.matches();
	}

	public static <T> void agregar(ArrayList<T> lista, T elemento) {
		lista.add(elemento);
	}

	public static <T extends Registrable> T buscar(ArrayList<T> lista, String codigo) {
		for (T elemento : lista) {
			if (elemento.getCodigo().equals(codigo)) {
				return elemento;
			}
		}
		return null;
	}

	public static <T extends Registrable> boolean eliminar(ArrayList<T> lista, String codigo) {
		T elemento = buscar(lista, codigo);
		if (elemento == null) {
			return false;
		}
		lista.remove(elemento);
		return true;
	}

	public static <T extends Registrable> void guardarArchivo(ArrayList<T> lista, String nombreArchivo) {
		new File("datos").mkdirs();
		try (FileWriter fw = new FileWriter(nombreArchivo)) {
			for (T elemento : lista) {
				fw.write(elemento.aLinea() + "\n");
			}
		} catch (IOException e) {
			System.out.println("Error al guardar " + nombreArchivo);
		}
	}

	public static ArrayList<String> leerArchivo(String nombreArchivo) {
		ArrayList<String> lineas = new ArrayList<>();
		File archivo = new File(nombreArchivo);
		if (!archivo.exists()) {
			return lineas;
		}
		try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				if (!linea.isEmpty()) {
					lineas.add(linea);
				}
			}
		} catch (IOException e) {
			System.out.println("Error al leer " + nombreArchivo);
		}
		return lineas;
	}

	public static <T extends Registrable> void llenarTabla(DefaultTableModel modelo, ArrayList<T> lista) {
		modelo.setRowCount(0);
		for (T elemento : lista) {
			modelo.addRow(elemento.aFila());
		}
	}
}
