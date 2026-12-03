
package ejercicio21;

/**
 *
 * @author 09_1DAW
 */
public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Libro1","Autor1");
        Libro libro2 = new Libro("Libro1","Autor1",500);
        
        libro1.mostrar();
        libro2.mostrar();
    }
}
