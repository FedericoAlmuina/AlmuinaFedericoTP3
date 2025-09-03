
package Ejercicio4;


public class GallinaMain {
    public static void main(String[] args) {
        Gallina gallina1 = new Gallina("G001", 5);
        Gallina gallina2 = new Gallina("G002", 8);

        gallina1.mostrarEstado();
        gallina2.mostrarEstado();

        // Acciones
        gallina1.envejecer();
        gallina1.ponerHuevo();
        
        gallina2.ponerHuevo();
        gallina2.envejecer();
        
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
    }
}