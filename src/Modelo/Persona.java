package Modelo;
 // Modelo: clase abstracta Persona, padre de Socio y Usuario - Denis Cisneros

 /**Clase abstracta con los datos comunes de las personas del sistema.
  * De ella heredan Socio y Usuario.
  * /


public abstract class Persona {

	private String cedula;
	private String nombres;
	private String apellidos;
	private String correo;

	public Persona(String cedula, String nombres, String apellidos, String correo) {
		this.cedula = cedula;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.correo = correo;
	}

	public String getNombreCompleto() {
		return nombres + " " + apellidos;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}
}
