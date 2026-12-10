
package modelo;

/**
 *
 * @author 09_1DAW
 */
public class alumno {

    private String nombre;
    private double nota;
    
    public alumno(String nombre,double nota){
        this.nombre = nombre;
        this.nota = nota;
    }
    public String getNombre(){
        return nombre;
    }
    public double getNota(){
        return nota;
    }
    void mostrarInformacion(){
        System.out.println("Nombre: "+nombre+"\nNota: "+nota);
    }
}
