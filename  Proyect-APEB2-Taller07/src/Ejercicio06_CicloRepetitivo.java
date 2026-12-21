import java.util.Scanner;
/**
 * Ejercicio 06: Analice el siguiente código

Scanner entrada = new Scanner(System.in);
String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", 
* "Jennifer", "Alcides"};
String inicial;
boolean bandera = true;
while(bandera){
    System.out.println("Ingrese una letra");
    inicial = entrada.nextLine();
 }
Modifique el ciclo repetitivo para que salga del mismo, cuando el usuario 
* ingrese por teclado una letra que coincida con la primera letra de los 
* "nombres" contenidos en del arreglo estudiantes. Debe usar un ciclo repetitivo 
* para recorrer el arreglo estudiantes, y no quemar de forma constante dichas
* iniciales, imagine que estudiantes podría contener millón de nombres, por lo
* que fijar iniciales, es ineficiente.
 * @author Valeria Agreda y Doménica Guamán
 * @version 1.0
 */

public class Ejercicio06_CicloRepetitivo {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String inicial;
        String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark",
            "Jennifer", "Alcides"};
        boolean bandera = true;
        while (bandera){
            System.out.print("Ingrese una letra: ");
            inicial = tcl.nextLine();
            for (int i = 0; i < estudiantes.length; i++) {
                if (estudiantes[i].substring(0, 1).equalsIgnoreCase(inicial)){
                    bandera = false;
                    break;
                }
            }
        }
        System.out.println("La letra coincide con una inicial");
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese una letra: D
Ingrese una letra: G
Ingrese una letra: P
Ingrese una letra: L
La letra coincide con una inicial
BUILD SUCCESSFUL (total time: 18 seconds)

 */
