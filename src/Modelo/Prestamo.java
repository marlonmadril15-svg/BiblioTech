package Modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Préstamo de un libro a un socio.
 * Guarda quién se llevó qué libro, cuándo y hasta cuándo debe devolverlo.
 */
public class Prestamo implements Registrable {

	public static final int DIAS_PRESTAMO = 7;
	public static final int MAX_PRESTAMOS = 3;
	public static final double MULTA_POR_DIA = 0.25;

	private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	private String codigo;
	private String cedulaSocio;
	private String isbn;
	private LocalDate fechaPrestamo;
	private LocalDate fechaLimite;
	private String estado;
	private double multa;

	public Prestamo(String codigo, String cedulaSocio, String isbn, LocalDate fechaPrestamo) {
		this.codigo = codigo;
		this.cedulaSocio = cedulaSocio;
		this.isbn = isbn;
		this.fechaPrestamo = fechaPrestamo;
		this.fechaLimite = fechaPrestamo.plusDays(DIAS_PRESTAMO);
		this.estado = "ACTIVO";
		this.multa = 0;
	}

	/**
	 * Crea un Prestamo a partir de una línea del archivo.
	 * Formato: codigo;cedulaSocio;isbn;fechaPrestamo;fechaLimite;estado;multa
	 */
	public static Prestamo desdeLinea(String linea) {
		String[] datos = linea.split(";");
		Prestamo p = new Prestamo(datos[0], datos[1], datos[2], LocalDate.parse(datos[3]));
		p.fechaLimite = LocalDate.parse(datos[4]);
		p.estado = datos[5];
		p.multa = Double.parseDouble(datos[6]);
		return p;
	}

	/**
	 * Calcula la multa: días de retraso por 0,25 dólares.
	 * Si se devuelve a tiempo, la multa es 0.
	 */
	public double calcularMulta(LocalDate fechaDevolucion) {
		long diasRetraso = fechaDevolucion.toEpochDay() - fechaLimite.toEpochDay();
		if (diasRetraso <= 0) {
			return 0;
		}
		return diasRetraso * MULTA_POR_DIA;
	}

	/** Marca el préstamo como devuelto y guarda la multa. */
	public void devolver(double multa) {
		this.estado = "DEVUELTO";
		this.multa = multa;
	}

	public boolean estaActivo() {
		return estado.equals("ACTIVO");
	}

	@Override
	public String getCodigo() {
		return codigo;
	}

	@Override
	public String aLinea() {
		return codigo + ";" + cedulaSocio + ";" + isbn + ";" + fechaPrestamo + ";" + fechaLimite + ";" + estado + ";"
				+ multa;
	}

	@Override
	public Object[] aFila() {
		Object[] fila = { codigo, cedulaSocio, isbn, fechaPrestamo.format(FORMATO), fechaLimite.format(FORMATO),
				estado, String.format("$%.2f", multa) };
		return fila;
	}

	public String getCedulaSocio() {
		return cedulaSocio;
	}

	public String getIsbn() {
		return isbn;
	}

	public LocalDate getFechaPrestamo() {
		return fechaPrestamo;
	}

	public LocalDate getFechaLimite() {
		return fechaLimite;
	}

	public String getEstado() {
		return estado;
	}

	public double getMulta() {
		return multa;
	}

	@Override
	public String toString() {
		return "Prestamo [codigo=" + codigo + ", socio=" + cedulaSocio + ", isbn=" + isbn + ", estado=" + estado + "]";
	}
}
