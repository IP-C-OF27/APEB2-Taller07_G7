
import java.util.Arrays;
import java.util.Scanner;

/**
 * Ejercicio 0x: "Texto del enunciado del ejercicio/problema...."
 *
 * @author Valeria Agreda y Doménica Guamán
 * @version 1.0
 */
public class Ejercicio03_Arreglos {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamanio = 0;
        String marca;
        System.out.println("Dame tamaño: ");
        tamanio = tcl.nextInt();
        String marcas[] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while (true) {
                System.out.println("Deme marca: ");
                marca = tcl.next();
                char ini = marca.charAt(0);
                if (ini == 'A' || ini == 'C' || ini == 'T') {
                    System.out.println("ERROR");
                } else {
                    break;
                }
            }
            marcas[i] = marca;
        }
        System.out.println("INGRESOS EXITOSOS DE LA MARCA INGR SON: ");
        System.out.println(Arrays.toString(marcas));

    }

}

/**
 * *
 * EVIDENCIA DEL RUN: 
 * Dame tama�o: 
3
Deme marca: 
A
ERROR
Deme marca: 
Ford
Deme marca: 
Nissan
Deme marca: 
BMW
INGRESOS EXITOSOS DE LA MARCA INGR SON: 
[Ford, Nissan, BMW]
 */
