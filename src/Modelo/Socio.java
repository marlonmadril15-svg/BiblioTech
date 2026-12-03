package Modelo;
/**
 * Socio de la biblioteca. Hereda los datos personales de Persona
 * y agrega el teléfono y el tipo de socio.
 */
public class Socio extends Persona implements Registrable {

	private String telefono;
	private String tipo;

	public Socio(String cedula, String nombres, String apellidos, String correo, String telefono, String tipo) {
		super(cedula, nombres, apellidos, correo);
		this.telefono = telefono;
		this.tipo = tipo;
	}

	public static Socio desdeLinea(String linea) {
		String[] datos = linea.split(";");
		return new Socio(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5]);
	}

	@Override
	public String getCodigo() {
		return getCedula();
	}

	@Override
	public String aLinea() {
		return getCedula() + ";" + getNombres() + ";" + getApellidos() + ";" + getCorreo() + ";" + telefono + ";" + tipo;
	}

	@Override
	public Object[] aFila() {
		Object[] fila = { getCedula(), getNombres(), getApellidos(), getCorreo(), telefono, tipo };
		return fila;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	@Override
	public String toString() {
		return "Socio [cedula=" + getCedula() + ", nombre=" + getNombreCompleto() + ", tipo=" + tipo + "]";
	}
}
