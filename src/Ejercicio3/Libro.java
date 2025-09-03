
package Ejercicio3;

public class Libro {
    private String titulo;
    private String autor;
    private int añoPublicacion;

    public Libro(String titulo, String autor, int añoPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAñoPublicacion(añoPublicacion);
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAñoPublicacion() { return añoPublicacion; }

    // Setter con validación
    public void setAñoPublicacion(int año) {
        if (año > 1450 && año <= 2024) { // Validación razonable
            this.añoPublicacion = año;
        } else {
            System.out.println("Año de publicación inválido: " + año);
        }
    }

    public void mostrarInfo() {
        System.out.println("Libro: " + titulo);
        System.out.println("Autores: " + autor);
        System.out.println("Año: " + añoPublicacion);
    }
}
