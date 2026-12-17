
package principal;
import utilidades.GeneradorCodigo;
import java.util.Scanner;
import modelo.TipoAnimal;
import modelo.*;
/**
 *
 * @author 09_1DAW
 */
public class Principal{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nombre: ");
        String nombre = sc.nextLine();
        System.out.println("1. PERRO \n2. GATO \n3. AVE \n4. EXOTICO \nIntroduce una opcion: ");
        int opcion = sc.nextInt();
        TipoAnimal tipo;
        switch (opcion){
            case 1: tipo = TipoAnimal.PERRO;
            break;
            case 2: tipo = TipoAnimal.GATO;
            break;
            case 3: tipo = TipoAnimal.AVE;
            break;
            case 4: tipo = TipoAnimal.EXOTICO;
            break;
            
            default: tipo = TipoAnimal.PERRO;
    }
        System.out.println("Edad: ");
        int edad = sc.nextInt();
        System.out.println("Peso: ");
        double peso = sc.nextDouble();
        
        Mascota mascota1 = new Mascota(nombre,tipo,edad,peso);
        Mascota mascota2 = new Mascota(nombre,tipo);
        
        Veterinario veterinario1 = new Veterinario("Carlos","1");
        Veterinario veterinario2 = new Veterinario("Paula","2");
        
        Consulta consulta1 = new Consulta(mascota1,veterinario1,false);
        Consulta consulta2 = new Consulta(mascota2,veterinario2,true);
        
        consulta1.mostrarResumen();
        consulta2.mostrarResumen();
        
        System.out.println("Numero total veterinarios: "+Veterinario.getTotalVeterinarios()+"Numero total consultas: "+Consulta.getContadorConsultas());
    }
}
