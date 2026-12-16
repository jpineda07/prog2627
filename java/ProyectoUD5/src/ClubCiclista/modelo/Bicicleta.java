package ClubCiclista.modelo;

/**
 *
 * @author 09_1DAW
 */
public class Bicicleta {
    //Atributos 

    private String marca;
    private String modelo;

    private enum tipoBicicleta {
        CARRETERA, MONTAÑA, GRAVEL;
    }
    private double peso;

    public Bicicleta(String marca,String modelo,double peso,enum tipoBicicleta) {
        this.marca = marca;
        this.modelo = modelo;
        this.peso = peso;
        this.tipoBicicleta = tipoBicicleta;
    }
    
    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public enum getTipoBicicleta(){
        return tipoBicicleta;
    }
    public double peso getPeso(){
        return peso;
    }
    
    public void mostrarInformacion(){
        System.out.println("Marca: "+marca+"\nModelo: "+modelo+"\nTipo de bicicleta: "+tipoBicicleta+"\nPeso: "+peso);
    }
}
