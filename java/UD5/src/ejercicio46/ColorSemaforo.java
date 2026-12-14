
package ejercicio46;

/**
 *
 * @author 09_1DAW
 */
public enum ColorSemaforo {
    ROJO(1),AMARILLO(2),VERDE(3);
    
    private int color;
    
    ColorSemaforo(int color){
    this.color = color;
}
    public int getColor() {
        return color;
    }
}
