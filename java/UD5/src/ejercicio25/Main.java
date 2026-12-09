package ejercicio25;

/**
 *
 * @author 09_1DAW
 */
public class Main {

    public static void main(String[] args) {
        Persona p1 = new Persona("Jose", 19);
        Persona p2 = new Persona("Carlos", 18);

        System.out.println("Personas iniciales:");
        p1.mostrarInformacion();
        p2.mostrarInformacion();

        System.out.println("Modificamos la edad de Jose:");
        p1.setEdad(21);
        p1.mostrarInformacion();

        System.out.println("Intentamos asignar una edad negativa:");
        p1.setEdad(-5);
        p1.mostrarInformacion();
    }

}

