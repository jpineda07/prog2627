
package modelo;

/**
 *
 * @author 09_1DAW
 */
public enum TipoAnimal {
    PERRO (35.0),
    GATO (30.0),
    AVE (25.0),
    EXOTICO (45.0);
    
    //Atributos 
    private double tarifaBase;
    
    private TipoAnimal(double tarifaBase){
        this.tarifaBase = tarifaBase;
    }
    
    public double getTarifaBase() {
        return tarifaBase;
    }
}


