
package ejercicio19;

/**
 *
 * @author 09_1DAW
 */
public class Persona {
    //Atributos
    String nombre;
    int edad;
    
    void mostrar(){
        System.out.println("Nombre: "+ nombre);
        System.out.println("Edad: "+ edad);
    }
    
    public Persona(String nombre,int edad){
        this.nombre = nombre;
        this.edad= edad;
    }
}
