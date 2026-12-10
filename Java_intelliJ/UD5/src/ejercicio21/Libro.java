
package ejercicio21;

/**
 *
 * @author 09_1DAW
 */
public class Libro {
    //Atributos
    String nombre;
    String autor;
    int numeroPaginas;
    
    void mostrar(){
        System.out.println("Nombre: "+ nombre);
        System.out.println("Autor: "+ autor);
        System.out.println("Numero de paginas: "+ numeroPaginas);
    }
    public Libro(String nombre,String autor){
        
        this.nombre=nombre;
        this.autor=autor;
        this.numeroPaginas=100;
    }
    public Libro(String nombre,String autor, int numeroPaginas){
        
        this.nombre=nombre;
        this.autor=autor;
        this.numeroPaginas=numeroPaginas;
    }
   
}
