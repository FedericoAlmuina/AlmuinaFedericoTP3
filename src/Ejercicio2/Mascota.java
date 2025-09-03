
package Ejercicio2;


public class Mascota {
    public String nombre;
    public String especie;
    private int edad;

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.println("Mascota: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad + " años");
        System.out.println("\n");
    }

    public void cumplirAnios() {
        edad++;
        System.out.println("¡Feliz cumpleaños! " + nombre + " ahora tiene " + edad + " años");
    }
}
