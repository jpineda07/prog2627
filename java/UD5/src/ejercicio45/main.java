package ejercicio45;

/**
 *
 * @author 09_1DAW
 */
public class main {

    public static void main(String[] args) {
        DiaSemana dia = DiaSemana.SABADO;

        System.out.println("Es " + dia);
        switch (dia) {
            case SABADO, DOMINGO:
                System.out.println("Fin de semana");
                break;
            default:
                System.out.println("Dia laborable");
        }
    }
}
