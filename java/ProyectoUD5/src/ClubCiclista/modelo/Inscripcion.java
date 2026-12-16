
package ClubCiclista.modelo;

/**
 *
 * @author 09_1DAW
 */
public class Inscripcion {
    //Atributos 
    
    private Ciclista ciclista;
    private Ruta ruta;
    private double velocidadMedia;
    private static int numInscripciones;
    
    public Inscripcion(Ciclista ciclista,Ruta ruta,double velocidadMedia,){
        this.ciclista = ciclista;
        this.ruta = ruta;
        this.velocidadMedia= velocidadMedia;
        
        numInscripciones++;
    }
    
    public void mostrarInformacion(){
        System.out.println("Ciclistta: "+ciclista+"\nRuta: "+ruta+"\Velocidad media: "+velocidadMedia);
    }
    
    puublic double CalcularTiempoEstimado(){
        
    }
    public static int getNumInscripciones(){
        
    }
}
