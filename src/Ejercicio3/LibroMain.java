
package Ejercicio3;

public class LibroMain {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Padre rico, padre pobre", "Rober Kiyosaki y Sharon Lechter", 1997);
        libro1.mostrarInfo();
        
        // Intentar modificar con valor inválido
        libro1.setAñoPublicacion(1810);
        
        // Modificar con valor válido
        libro1.setAñoPublicacion(2008);
        libro1.mostrarInfo();
    }
}