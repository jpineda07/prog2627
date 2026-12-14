
package ejercicio27;

/**
 *
 * @author 09_1DAW
 */
public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo > 0 ? saldo : 0;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Ingreso realizado correctamente.");
        } else {
            System.out.println("El ingreso debe ser mayor que cero.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("La retirada debe ser mayor que cero.");
        } else if (cantidad > saldo) {
            System.out.println("No hay saldo suficiente.");
        } else {
            saldo -= cantidad;
            System.out.println("Retirada realizada correctamente.");
        }
    }

    public void mostrarInformacion() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo + " euros");
    }
}
