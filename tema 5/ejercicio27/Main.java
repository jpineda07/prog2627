
package ejercicio27;

/**
 *
 * @author 09_1DAW
 */
public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Jose", 500);

        cuenta.mostrarInformacion();

        System.out.println("Probamos diferentes operaciones:");
        cuenta.ingresar(100);
        cuenta.retirar(50);
        cuenta.retirar(1000);
        cuenta.ingresar(0);
        cuenta.retirar(-20);

        System.out.println("Estado de la cuenta:");
        cuenta.mostrarInformacion();
    }
}
