
package Ejercicio2;

public class MascotaMain {
    public static void main(String[] args) {
        Mascota mascota1 = new Mascota("Lucky", "Perro", 13);
        mascota1.mostrarInfo();
        mascota1.cumplirAnios();
        mascota1.mostrarInfo();
        
        Mascota mascota2 = new Mascota("Mila", "Gato", 3);
        mascota2.mostrarInfo();
        mascota2.cumplirAnios();
        mascota2.mostrarInfo();
    }
}
