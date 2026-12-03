package Control;

public class Regex {

	public static final String CEDULA = "^\\d{10}$";
	public static final String NOMBRE = "^[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+(\\s[A-ZÁÉÍÓÚÑ][a-záéíóúñ]+)?$";
	public static final String CORREO = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[a-z]{2,}$";
	public static final String CELULAR = "^09\\d{8}$";
	public static final String ISBN = "^(\\d{10}|\\d{13})$";
	public static final String AUTOR = "^[A-Za-zÁÉÍÓÚáéíóúÑñ .]{3,60}$";
	public static final String ANIO = "^\\d{4}$";
	public static final String NUMERO = "^[1-9]\\d*$";
	public static final String USUARIO = "^[a-zA-Z0-9._]{4,20}$";
	public static final String CLAVE = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%&!*])\\S{8,}$";
}
