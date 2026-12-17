
package modelo;

/**
 *
 * @author 09_1DAW
 */
public class Consulta {
    
    //Atributos
    
    private int idConsulta;
    private Mascota mascota;
    private Veterinario veterinario;
    private boolean urgente;
    
    private static int contadorConsultas = 0;
    public static final double RECARGO_URGENCIA = 15.0;
    
    public Consulta(Mascota mascota, Veterinario veterinario,boolean urgente){
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.urgente = urgente;
        
        this.idConsulta = contadorConsultas++;
    }
    
    public double calcularCosteTotal(){
        if(urgente == true){
            return /*tipo animal por poner +*/ RECARGO_URGENCIA;
        }else{
            return /*tipo animal por poner +*/ 0;
        }
    }
    
    public void mostrarResumen(){
        System.out.println("Id consulta: "+idConsulta+"\nDatos de la mascota: ");
        mascota.mostrarInformacion();
        System.out.println("Veterinario: ");
        veterinario.mostrarInformacion();
        System.out.println("Urgente?: "+urgente+"Coste total: "+calcularCosteTotal());
        
    }
        
    public static int getContadorConsultas() {
        return contadorConsultas;
    }        
}
