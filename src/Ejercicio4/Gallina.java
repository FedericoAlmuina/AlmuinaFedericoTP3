
package Ejercicio4;

public class Gallina {
    public String idGallina;
    private int edad;
    private int huevosPuestos;

    public Gallina(String id, int edadInicial) {
        this.idGallina = id;
        this.edad = edadInicial;
        this.huevosPuestos = 0;
    }

    public void ponerHuevo() {
        if (edad > 6) { // Edad mínima para poner huevos
            huevosPuestos++;
            System.out.println(idGallina + " puso un huevo. Total: " + huevosPuestos);
        } else {
            System.out.println(idGallina + " es demasiado joven para poner huevos");
        }
    }

    public void envejecer() {
        edad++;
        System.out.println(idGallina + " cumplió un año. Edad actual: " + edad);
    }

    public void mostrarEstado() {
        System.out.println("Gallina ID: " + idGallina);
        System.out.println("Edad: " + edad + " meses");
        System.out.println("Huevos puestos: " + huevosPuestos);
    }
}
