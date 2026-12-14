
package ejercicio7;

/**
 *
 * @author 09_1DAW
 */
public class temperatura {
    
    //Atributos
    double celsius;
    String unidadMedida;
    
    //Metodos
    
    public void mostrarTemperatura(){
        System.out.println("Temperatura: "+celsius+" Unidad: "+unidadMedida);
    }
    
    public boolean esTemperaturaNegativa(){
        return celsius < 0;
        
    }
    
    public double convertirAFahrenheit(){
        
        return celsius * (9/5) +32;
        
    }
}
