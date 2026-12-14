
package ejercicio20;

/**
 *
 * @author 09_1DAW
 */
public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto("Bici",400,50);
        Producto p2 = new Producto("Bici electrica",1000,25);
        Producto p3 = new Producto("Moto",2000,200);
        
        p1.mostrar();
        p2.mostrar();
        p3.mostrar();
    }
}
