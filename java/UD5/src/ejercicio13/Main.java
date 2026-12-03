
package ejercicio13;

/**
 *
 * @author 09_1DAW
 */
public class Main {
    public static void main(String[] args) {
        
        // Creamos un objeto de tipo Persona
        Persona persona1 = new Persona();
        
        // Asignamos los valores
        persona1.nombre = "Laura";
        persona1.edad = 22;

         // Ejecutamos el método saludar()
        persona1.saludar();
         // Mostramos la edad
        System.out.println("Tengo " + persona1.edad + " años.");

    }
    
}
