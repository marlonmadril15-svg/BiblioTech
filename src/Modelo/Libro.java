package Modelo;
/**
 * Libro del catálogo de la biblioteca: ISBN, título, autor, categoría,
 * año de publicación y número de ejemplares.
 */
public class Libro implements Registrable {

	private String isbn;
	private String titulo;
	private String autor;
	private String categoria;
	private int anio;
	private int ejemplares;

	public Libro(String isbn, String titulo, String autor, String categoria, int anio, int ejemplares) {
		this.isbn = isbn;
		this.titulo = titulo;
		this.autor = autor;
		this.categoria = categoria;
		this.anio = anio;
		this.ejemplares = ejemplares;
	}

	public static Libro desdeLinea(String linea) {
		String[] datos = linea.split(";");
		return new Libro(datos[0], datos[1], datos[2], datos[3], Integer.parseInt(datos[4]),
				Integer.parseInt(datos[5]));
	}

	@Override
	public String getCodigo() {
		return isbn;
	}

	@Override
	public String aLinea() {
		return isbn + ";" + titulo + ";" + autor + ";" + categoria + ";" + anio + ";" + ejemplares;
	}

	@Override
	public Object[] aFila() {
		Object[] fila = { isbn, titulo, autor, categoria, anio, ejemplares };
		return fila;
	}

	public String getIsbn() {
		return isbn;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public String getCategoria() {
		return categoria;
	}

	public int getAnio() {
		return anio;
	}

	public int getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(int ejemplares) {
		this.ejemplares = ejemplares;
	}

	@Override
	public String toString() {
		return "Libro [isbn=" + isbn + ", titulo=" + titulo + ", autor=" + autor + "]";
	}
}
