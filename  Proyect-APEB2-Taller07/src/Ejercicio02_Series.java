import java.util.Scanner;
/**
 * Ejercicio 02: "Escriba un programa que permita presentar la siguiente serie:
    1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos "
 * @author Valeria Agreda y Doménica Guamán
 * @version 1.0
 */
public class Ejercicio02_Series{
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);   
        int lim, fibA=1,fibE=1, primo=2, sig;
        boolean SiPrimo;
        System.out.print("Ingrese limite de serie: ");
        lim = tcl.nextInt();
        for (int i = 1; i <= lim; i++) {
            System.out.print(fibA +"/" + primo);
            if (i<lim) {
                System.out.print(", ");
            }
           sig = fibA + fibE;
           fibA = fibE;
           fibE = sig;
           do{
                primo++;
                SiPrimo = true;
                for (int d = 2; d * d <= primo; d++){
                    if (primo % d == 0){
                        SiPrimo = false;
                        break;
                    }
                }
            }while(!SiPrimo);
        }  
        System.out.println();
    }
}
/***
 * EVIDENCIA DEL RUN:
 * Ingrese limite de serie: 7
    1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17
    BUILD SUCCESSFUL (total time: 3 seconds)
 */