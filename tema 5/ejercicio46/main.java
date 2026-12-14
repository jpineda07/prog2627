
package ejercicio46;

import java.util.Scanner;

/**
 *
 * @author 09_1DAW
 */
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca un color: \n1.ROJO\n2.AMARILLO\n3.VERDE");
        int opcion = sc.nextInt();
        
        ColorSemaforo color;
        
        switch (opcion) {
            case 1:
                color = ColorSemaforo.ROJO;
                break;
            case 2:
                color = ColorSemaforo.AMARILLO;
                break;
            case 3:
                color = ColorSemaforo.VERDE;
                break;
            default:
                System.out.println("Opción no válida.");
                sc.close();
                return;
        }

        switch (color) {
            case ROJO:
                System.out.println("Detenerse.");
                break;
            case AMARILLO:
                System.out.println("Precaución.");
                break;
            case VERDE:
                System.out.println("Continuar.");
                break;
        }

    }
}
