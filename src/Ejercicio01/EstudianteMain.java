
package Ejercicio01;

public class EstudianteMain {

    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Federico", "Almuina", "Programación II", 7);
        estudiante1.mostrarInfo();
        estudiante1.subirCalificacion(1.5);
        estudiante1.bajarCalificacion(2);
    }
}
