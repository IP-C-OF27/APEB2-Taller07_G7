import java.util.Scanner;
/**
 * Ejercicio 04: "Dado el arreglo; determinar cuantos elementos están arriba de 
 * la media aritmética y cuantos están por debajo de la media aritmética.
 int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};"
 * @author Valeria Agreda y Doménica Guamán
 * @version 1.0
 */

public class Ejercicio04_Arreglo1 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);   
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0, conteo = 0, conteoSup = 0, conteoInf = 0;
        double media = 0;
        for (int i : arreglo ){
            sumatoria += i ;
        }
        media = (double)sumatoria / arreglo.length;
        for (int i=0; i< arreglo.length; i++){
            if(arreglo[i] > media){
                conteoSup++;
            } else if (arreglo[i] < media)
                conteoInf++;
        }
        System.out.printf("Por arriba de %.1f hay: %d%n", media, conteoSup);
        System.out.printf("Por debajo de %.1f hay: %d%n", media, conteoInf);
        tcl.close(); 
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run-single:
 Por arriba de 9,5 hay: 8
 Por debajo de 9,5 hay: 5
 BUILD SUCCESSFUL (total time: 0 seconds)

 */

