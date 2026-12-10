
package ejercicio36;

/**
 *
 * @author 09_1DAW
 */
public class PaginaWeb {
    
    private String titulo;
    private static int visitas;
    
    public PaginaWeb(String titulo){
        this.titulo = titulo;
    }
    public void visitar(){
        visitas++;
    }
    public static int getVisitas(){
        return visitas;
    }
}
