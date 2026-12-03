
package ejercicio25;

/**
 *
 * @author 09_1DAW
 */
public class Persona {
    //Atributos
    private String nombre;
    private int edad;
    
    //constructor
    
    public Persona(String nombre , int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    //getter setter
    public String getNombre(){
        return nombre;
    }
    public void setNombre(){
        this.nombre = nombre;
    }
    public int getEdad(){
        return edad;
    }
    public void setEdad(){
        if(edad>=0){
            this.edad = edad;   
        }
    }
}
