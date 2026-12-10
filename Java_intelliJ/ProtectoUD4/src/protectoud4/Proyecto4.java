
package protectoud4;

import java.util.Scanner;

/**
 *
 * @author 03_1DAW, 04_1DAW, 09_1DAW
 */

public class Proyecto4 {
    
    public static void main(String[] args) {
        
        // Variables
        String[] nombresAlumnos = {"Ana", "Carlos", "Maria", "Pablo", "Lucia"};
        
        double[] calificaciones = {8.5, 4.2, 9.0, 6.3, 3.8};
        
        int seleccion;
        
        double media, maxima, minima;
        
        int aprobados, suspensos;
        
        
        // Menu
        Scanner entrada = new Scanner(System.in);
        
        seleccion = menu(entrada);
        
        System.out.println("Se ha seleccionado: " + seleccion);
        
        if(seleccion == 1) {
            
            mostrarAlumnos(nombresAlumnos, calificaciones);
            
        } else if(seleccion == 2) {
            
            media = calcularMedia(calificaciones);
            
            maxima = calcularMaximo(calificaciones);
            
            minima = calcularMinimo(calificaciones);
            
            aprobados = contarAprobados(calificaciones);
            
            suspensos = calificaciones.length - aprobados;
            
            
            System.out.println("Nota media: " + media);
            System.out.println("Nota Maxima: " + maxima);
            System.out.println("Nota minima: " + minima);
            System.out.println("Nº Aprobados: " + aprobados);
            System.out.println("Nº Suspensos: " + suspensos);
            
        } else if (seleccion == 3){
            
            buscarAlumno(nombresAlumnos, calificaciones);
            
        } else if (seleccion == 4) {
            
            mostrarAprobados(calificaciones, nombresAlumnos);
            
        } else if (seleccion == 5) {
            
            analizarNombre();
            
        } else if (seleccion == 0) {
            
            System.out.println("Saliendo...");
            
        } else {
            
            System.out.println("No se ha seleccionado algo valido, saliendo...");
            
        }
        
        // RETOS DE AMPLIACION
        Scanner entrada2 = new Scanner(System.in);
        
        // Reto A
        String codigo;
        
        boolean retoA, retoB, retoC;
        
        System.out.println("Introduce un codigo:");
        
        codigo = entrada2.nextLine();
        
        System.out.println(codigo);
        
        retoA = codigo.matches("[A-Z]{3}[0-9]{4}");
        
        System.out.println("Reto A: " + retoA);
        
        // Reto B
        String nombreUsuario;
        
        System.out.println("Introduce un numero de usuario: ");
        
        nombreUsuario = entrada2.nextLine();
        
        retoB = nombreUsuario.matches("[a-zA-Z0-9]{5,10}");
        
        System.out.println("Reto B: " + retoB);
        
        
        // Reto C
        String cadenaDigitos;
        
        System.out.println("Introduce una cadena: ");
        
        cadenaDigitos = entrada2.nextLine();
        
        retoC = cadenaDigitos.matches("[0-9]+");
        
        System.out.println("Reto C: " + retoC);
        
    }
    /**
     * 
     * @param opcion
     * @return 
     */
    public static int menu(Scanner opcion) {
        
        int seleccion;
        
        int opcionSeleccionada;
        
        System.out.println("==== GESTOR DE ALUMNOS ====");
        
        System.out.println("1. Mostrar todos los alumno");
        System.out.println("2. Mostrar estadisticas de notas");
        System.out.println("3. Buscar alumno por nombre");
        System.out.println("4. Mostrar alumnos aprobados");
        System.out.println("5. Analizar un nombre");
        System.out.println("0. Salir");
        
        System.out.println("Selecciona una opcion:");
        
        opcionSeleccionada = opcion.nextInt();
        
        switch (opcionSeleccionada) {
            
            case 1:
                seleccion=1;
                break;
            case 2:
                seleccion=2;
                break;
            case 3:
                seleccion=3;
                break;
            case 4:
                seleccion=4;
                break;
            case 5:
                seleccion=5;
                break;
            case 0:
                seleccion=0;
                break;
            default:
                seleccion=-1;
            
        }
        
        
        return seleccion;

    }
    
    /**
     * 
     * @param nombres
     * @param notas 
     */
    public static void mostrarAlumnos(String[] nombres, double[] notas) {
        
        for (int i=0; i<nombres.length; i++) {
            
            System.out.println((i+1) + ". " + nombres[i] + " - " + notas[i]);
            
        }
        
        
    }
    
    /**
     * 
     * @param numeros
     * @return 
     */
    public static double sumar(double[] numeros) {

        if (numeros == null) {
            return 0;
        }

        double suma = 0;

        for (int i = 0; i < numeros.length; i++) {

            suma += numeros[i];

        }

        return suma;

    }
    
    /**
     * 
     * @param numeros
     * @return 
     */
    public static double calcularMedia(double[] numeros) {

        if (numeros == null) {
            return 0;
        }

        double suma;

        double media;

        suma = sumar(numeros);

        media = suma / numeros.length;

        return media;

    }
    
    /**
     * 
     * @param numeros
     * @return 
     */
    public static double calcularMaximo(double[] numeros) {

        if (numeros == null) {
            return 0;
        }

        double maximo = numeros[0];

        for (int i = 1; i < numeros.length; i++) {

            if (maximo <= numeros[i]) {
                maximo = numeros[i];
            }

        }

        return maximo;

    }
    
    /**
     * 
     * @param numeros
     * @return 
     */
    public static double calcularMinimo(double[] numeros) {

        if (numeros == null) {
            return 0;
        }

        double minimo = numeros[0];

        for (int i = 1; i < numeros.length; i++) {

            if (minimo >= numeros[i]) {
                minimo = numeros[i];
            }

        }

        return minimo;

    }
    
    /**
     * 
     * @param numeros
     * @return 
     */
    public static int contarAprobados(double[] numeros) {
        
        if(numeros == null) {
            return 0;
        }
        
        int numeroAprobados = 0;

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] >= 5) {
                numeroAprobados++;
            }

        }

        return numeroAprobados;

    }
    
    /**
     * 
     * @param alumnos
     * @param notas
     */
    public static void buscarAlumno(String[] alumnos, double[] notas){
        
        Scanner comparacion = new Scanner(System.in);
        
        boolean existe = false;
        
        String nombreEncontrado = "";
        
        double notaEncontrada = 0;
        
        System.out.println("Escribe el nombre del alumno deseado: ");
        
        String nombre = comparacion.nextLine();
        
        //nombre = nombre.toLowerCase();
        
        for (int i = 0; i < alumnos.length; i++) {
            
            if (nombre.equalsIgnoreCase(alumnos[i])){
                
                existe = true;
                
                nombreEncontrado = alumnos[i];
                
                notaEncontrada = notas[i];
                
            }
            
        }
        
        if (existe) {
            
            System.out.println("Nombre: " + nombreEncontrado + " - Nota: " + notaEncontrada);
            
        } else {
            
            System.out.println("No existe!");
            
        }
        
    }
    
    /**
     * 
     * @param numeros
     * @param alumnos 
     */
    public static void mostrarAprobados(double[] numeros, String[] alumnos) {
        
        for (int i = 0; i < numeros.length; i++) {
            
            if (numeros[i] >= 5) {
                
                System.out.println("Nombre: " + alumnos[i]);
            }
            
        }

    }
    
    /**
     * 
     */
    public static void analizarNombre() {
        
        Scanner entrada = new Scanner(System.in);
        
        String nombrePedido;
        
        int contador=0, contadorA=0, contadorE=0, contadorI=0, contadorO=0, contadorU=0;
        
        System.out.println("Introduce un nombre:");
        
        nombrePedido = entrada.nextLine();
        
        System.out.println("Nombre: " + nombrePedido);
        
        System.out.println("Numero de caractere: " + nombrePedido.length());
        
        System.out.println("Nombre en mayuscula: " + nombrePedido.toUpperCase());
        
        System.out.println("Nombre en minuscula: " + nombrePedido.toLowerCase());
        
        System.out.println("Primera letra: " + nombrePedido.charAt(0));
        
        for (int i=0; i < nombrePedido.length(); i++) {
            
            char caracter = nombrePedido.charAt(i);
            
            if (caracter == 'a' || caracter == 'e' || caracter == 'i' 
                    || caracter == 'o' || caracter == 'u') {
                
                contador++;
                
            } 
            if (caracter == 'a') contadorA++;
            
            if (caracter == 'e') contadorE++;
            
            if (caracter == 'i') contadorI++;
            
            if (caracter == 'o') contadorO++;
            
            if (caracter == 'u') contadorU++;
            
        }
        
        System.out.println("Numero de vocales: " + contador);
        System.out.println("Numero de a: " + contadorA);
        System.out.println("Numero de e: " + contadorE);
        System.out.println("Numero de i: " + contadorI);
        System.out.println("Numero de o: " + contadorO);
        System.out.println("Numero de u: " + contadorU);   
        
    }
    
}
