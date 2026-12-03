
package ejercicio17;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author 09_1DAW
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre = sc.nextLine();
        int maximo = sc.nextInt();
        Random generador = new Random();
        int numero = generador.nextInt(maximo + 1);
        System.out.println(nombre);
        System.out.println(numero);
    }
    
}
