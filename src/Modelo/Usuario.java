package Modelo;
/**
 * Usuario que puede iniciar sesión en el sistema. Hereda de Persona
 * y agrega el nombre de usuario, la clave y el rol (administrador o bibliotecario).
 */
public class Usuario extends Persona implements Registrable {

	private String usuario;
	private String clave;
	private String rol;

	public Usuario(String usuario, String clave, String rol, String cedula, String nombres, String apellidos,
			String correo) {
		super(cedula, nombres, apellidos, correo);
		this.usuario = usuario;
		this.clave = clave;
		this.rol = rol;
	}

	public static Usuario desdeLinea(String linea) {
		String[] datos = linea.split(";");
		return new Usuario(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6]);
	}

	public boolean claveCorrecta(String claveEscrita) {
		return clave.equals(claveEscrita);
	}

	public boolean esAdministrador() {
		return rol.equals("ADMINISTRADOR");
	}

	@Override
	public String getCodigo() {
		return usuario;
	}

	@Override
	public String aLinea() {
		return usuario + ";" + clave + ";" + rol + ";" + getCedula() + ";" + getNombres() + ";" + getApellidos() + ";"
				+ getCorreo();
	}

	@Override
	public Object[] aFila() {
		Object[] fila = { usuario, rol, getCedula(), getNombres(), getApellidos(), getCorreo() };
		return fila;
	}

	public String getUsuario() {
		return usuario;
	}

	public String getRol() {
		return rol;
	}

	@Override
	public String toString() {
		return "Usuario [usuario=" + usuario + ", nombre=" + getNombreCompleto() + ", rol=" + rol + "]";
	}
}
