package Modelo;
/**
 * Contrato que deben cumplir las clases del modelo que se guardan en archivo
 * y se muestran en tablas. Permite usar métodos genéricos con Socio, Usuario y Libro.
 */ 
public interface Registrable {

	String getCodigo();

	String aLinea();

	Object[] aFila();
}
