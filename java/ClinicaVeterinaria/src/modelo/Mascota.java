package modelo;
/**
 *
 * @author 09_1DAW
 */
public class Mascota {

    //Atributos
    private String nombre;
    private TipoAnimal tipo;
    private int edad;
    private double peso;
    private TipoAnimal tarifaBase;
    //Constructores
    public Mascota(String nombre, TipoAnimal tipo, int edad, double peso) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = edad;
        this.peso = peso;
    }

    public Mascota(String nombre, TipoAnimal tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }
    //Getters
    public String getNombre() {
        return nombre;
    }
    
    public TipoAnimal getTipo() {
        return tipo;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {

        return peso;
    }
    //Setters y validaciones.
    public void setNombre(String nombre) {
        if (nombre.equals(null) || nombre.equals("")) {
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }

    }

    public void setEdad(int edad) {
        if (edad < 0) {
            this.edad = 0;
        } else {
            this.edad = edad;
        }
    }

    public void setPeso(double peso) {
        if (peso < 0) {
            this.peso = 0.5;
        } else {
            this.peso = peso;
        }
        
    }
    public void mostrarInformacion(){
        System.out.println("Nombre :"+nombre+"\nTipo del animal: "+ tipo +"\nEdad: "+ edad + "\nPeso: "+ peso +"\nTarifa Base: "+tarifaBase.getTarifaBase());
        
    }
}
