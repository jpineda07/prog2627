
package modelo;

/**
 *
 * @author 09_1DAW
 */
public class Veterinario {
    
    //Atributos
    
    private String nombre;
    private String numeroColegiado;
    
    private static int totalVeterinarios = 0;
    
    public Veterinario(String nombre,String numeroColegiado){
        
        this.nombre = nombre;
        this.numeroColegiado = numeroColegiado;
        
        totalVeterinarios++;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNumeroColegiado() {
        return numeroColegiado;
    }
    
    public void mostrarInformacion(){
        System.out.println("Nombre: "+nombre+"\nNumero colegiado: "+numeroColegiado);
    }
    public static int getTotalVeterinarios(){
        return totalVeterinarios;
    }
    
}
