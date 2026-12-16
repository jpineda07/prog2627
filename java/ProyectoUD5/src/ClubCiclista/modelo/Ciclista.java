
package ClubCiclista.modelo;

/**
 *
 * @author 09_1DAW
 */
public class Ciclista {
   
    //Atributos
    private String nombre;
    private int edad;
    private Bicicleta bicicleta;
    private static int totalCiclistas;
    
    public Ciclista(String nombre,int edad,Bicicleta bicicleta,int totalCiclistas) {
        this.nombre = nombre;
        this.edad = edad;
        this.bicicleta = bicicleta;
        this.totalCiclistas = totalCiclistas;
    }
    
}
