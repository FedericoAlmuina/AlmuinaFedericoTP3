
package Ejercicio5;


public class NaveEspacial {
    public String nombre;
    private double combustible;
    private final double COMBUSTIBLE_MAXIMO = 100;

    public NaveEspacial(String nombre, double combustibleInicial) {
        this.nombre = nombre;
        this.combustible = combustibleInicial;
    }

    public void despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " despegó. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para despegar");
        }
    }

    public void avanzar(double distancia) {
        double combustibleNecesario = distancia * 0.5;
        
        if (combustible >= combustibleNecesario) {
            combustible -= combustibleNecesario;
            System.out.println(nombre + " avanzó " + distancia + " km. Combustible usado: " + 
                              combustibleNecesario + ", Restante: " + combustible);
        } else {
            System.out.println("Combustible insuficiente para avanzar " + distancia + " km");
        }
    }

    public void recargarCombustible(double cantidad) {
        if (combustible + cantidad <= COMBUSTIBLE_MAXIMO) {
            combustible += cantidad;
            System.out.println("Combustible recargado: " + cantidad + ", Total: " + combustible);
        } else {
            double exceso = (combustible + cantidad) - COMBUSTIBLE_MAXIMO;
            combustible = COMBUSTIBLE_MAXIMO;
            System.out.println("Tanque lleno. Se desbordaron " + exceso + " unidades");
        }
    }

    public void mostrarEstado() {
        System.out.println("Nave: " + nombre);
        System.out.println("Combustible: " + combustible + "/" + COMBUSTIBLE_MAXIMO);
    }
}
