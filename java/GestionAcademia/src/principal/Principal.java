
package principal;
import modelo.alumno;
import utilidades.CalculadoraNotas;

/**
 *
 * @author 09_1DAW
 */
public class Principal {
    public static void main(String[] args) {
        alumno a1 = new alumno("Jose",9);
        alumno a2 = new alumno("Raul",7);
        alumno a3 = new alumno("Pablo",8);
        
        System.out.println("Aprobado: "+CalculadoraNotas.esAprobado(a1.getNota()));
        System.out.println("Aprobado: "+CalculadoraNotas.esAprobado(a2.getNota()));
        System.out.println("Aprobado: "+CalculadoraNotas.esAprobado(a3.getNota()));
        
        System.out.println("Media de alumno 1 y 2: "+CalculadoraNotas.calcularMedia(a1.getNota(),a2.getNota()));
        System.out.println("Media de alumno 1 y 3: "+CalculadoraNotas.calcularMedia(a1.getNota(),a3.getNota()));
        System.out.println("Media de alumno 2 y 3: "+CalculadoraNotas.calcularMedia(a2.getNota(),a3.getNota()));

        
    }
}
