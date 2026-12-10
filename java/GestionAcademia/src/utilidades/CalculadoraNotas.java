
package utilidades;

/**
 *
 * @author 09_1DAW
 */
public class CalculadoraNotas {
    
    public static double esAprobado(double nota){
        if(nota >= 5){
            return nota;
        }else{
            return 0;
        }
    }
    public static double calcularMedia (double nota1, double nota2){
        return (nota1 + nota2)/2;
    }
}
