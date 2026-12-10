
package ejercicio30;

/**
 *
 * @author 09_1DAW
 */
public class main {
    public static void main(String[] args) {
        int n1 = 1;
        int n2= 2;
        double d1 = 50;
        double d2 = 0;
        
        System.out.println("Suma: " + Calculadora.sumar( n1, n2));
        System.out.println("Resta: " + Calculadora.restar( n1,  n2));
        System.out.println("Multiplicacion: " + Calculadora.multiplicar( n1,  n2));
        System.out.println("Division: " + Calculadora.dividir(d1, d2));
    }

}
