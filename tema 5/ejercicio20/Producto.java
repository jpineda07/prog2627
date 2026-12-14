
package ejercicio20;

/**
 *
 * @author 09_1DAW
 */
public class Producto {
    //Atributos
    String nombre;
    double precio;
    int stock;
    
    void mostrar(){
        System.out.println("Nombre: "+ nombre);
        System.out.println("Precio: "+ precio);
        System.out.println("Stock: "+ stock);
    }
    
    public Producto(String nombre,double precio, int stock){
        
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
    }
}
