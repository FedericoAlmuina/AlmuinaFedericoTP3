
package Ejercicio5;


public class NaveEspacialMain {
    public static void main(String[] args) {
        NaveEspacial nave1 = new NaveEspacial("Halcon Milenario", 40);
        
        nave1.mostrarEstado();
        nave1.despegar();
        
        // Intentar avanzar sin combustible suficiente
        nave1.avanzar(100);
        
        // Recargar y avanzar correctamente
        nave1.recargarCombustible(70);
        nave1.avanzar(50);
        
        nave1.mostrarEstado();
    }
}
