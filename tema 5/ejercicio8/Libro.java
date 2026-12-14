
package ejercicio8;

/**
 *
 * @author 09_1DAW
 */
public class Libro {
    
    //Atributos
    String titulo;
    String autor;
    int numeroPaginas;
    double precio;
    double descuento;
    
    //Metodos
    public void mostrarInformacion(){
        System.out.println("Titulo "+titulo+"\nAutor: "+autor+"\nNumero de paginas:"+numeroPaginas+"\nPrecio: "+precio);  
    }
    public boolean esLibroExtenso(){
        
        return numeroPaginas >300;
    }
    public double aplicarDescuento(){
        
        return precio * descuento;
        
    }
}
