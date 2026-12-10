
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
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public int getEdad(){
        return edad;
    }
    public void setEdad(int edad){
        if(edad>=0){
            this.edad = edad;   
        }
    }
     public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }

}
