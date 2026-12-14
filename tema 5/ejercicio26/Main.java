
package ejercicio26;

/**
 *
 * @author 09_1DAW
 */
public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto("Teclado", 25.5, 10);
        Producto p2 = new Producto("Ratón", 15, 20);
        Producto p3 = new Producto("Monitor", 150, 5);

        p1.setPrecio(30);
        p1.setStock(12);

        // Este precio negativo no se acepta.
        p1.setPrecio(-10);

        System.out.println("Inventario:");
        mostrarProducto(p1);
        mostrarProducto(p2);
        mostrarProducto(p3);
    }

    public static void mostrarProducto(Producto producto) {
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Precio: " + producto.getPrecio() + " euros");
        System.out.println("Stock: " + producto.getStock());
        System.out.println("Valor del stock: " + producto.calcularValorStock() + " euros");

    }
}
