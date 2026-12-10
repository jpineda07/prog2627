package ejercicio35;

/**
 *
 * @author 09_1DAW
 */
public class main {

    public static void main(String[] args) {
        Alumno a1 = new Alumno("Jose", 19);
        Alumno a2 = new Alumno("Pablo", 20);
        Alumno a3 = new Alumno("Fran", 21);
        Alumno a4 = new Alumno("Carlos", 22);
        
        System.out.println("Nombre: "+a1.getNombre());
        System.out.println("Nombre: "+a2.getNombre());
        System.out.println("Nombre: "+a3.getNombre());
        System.out.println("Nombre: "+a4.getNombre());
       
    }
}
