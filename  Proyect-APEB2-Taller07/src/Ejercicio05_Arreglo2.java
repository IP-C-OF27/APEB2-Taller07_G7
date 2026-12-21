
import java.util.Scanner;

/**
 * Ejercicio 05: "Dados los siguientes arreglos
 *
 * double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8}; String[] estudiantes =
 * {"Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez", "Julia Johnson", "Mark
 * Cook", "Jennifer Manning", "Juan Vasquez"}; Genere los datos para el arreglo.
 *
 * String[] promediosCualitativos = new String[7];
 *
 * Promedio Regular son todas las notas >=0 y <=5.9
 * Promedio Bueno son todas las notas >=6 y <=8.9
 * Promedio Sobresaliente son todas las notas >=9 y <=10 Finalmente presentar un
 * reporte como el que sigue:
 *
 * Kimberly Gonzalez promedio: 10,00 promedio cualitativo ? Mark Hogan promedio:
 * 10,00 promedio cualitativo ? Teresa Martinez promedio: 9,10 promedio
 * cualitativo ? Julia Johnson promedio: 7,00 promedio cualitativo ? Mark Cook
 * promedio: 6,10 promedio cualitativo ? Jennifer Manning promedio: 4,00
 * promedio cualitativo ? Juan Vasquez promedio: 8,00 promedio cualitativo ?"
 * @author Valeria Agreda y Doménica Guamán @version 1.0
 */
public class Ejercicio05_Arreglo2 {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
        String[] estudiantes = {
            "Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez",
            "Julia Johnson", "Mark Cook", "Jennifer Manning", "Juan Vasquez"
        };
        String[] promediosCuali = new String[7];

        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] >= 0 && promedios[i] <= 5.9) {
                promediosCuali[i] = "Promedio Regular";
            } else if (promedios[i] >= 6 && promedios[i] <= 8.9) {
                promediosCuali[i] = "Promedio Bueno";
            } else if (promedios[i] >= 9 && promedios[i] <= 10) {
                promediosCuali[i] = "Promedio Sobresaliente";
            } else {
                  promediosCuali[i] = "Fuera de rango";  
            }
        }
        for (int i = 0; i < estudiantes.length; i++){
            System.out.printf("%s promedio: %.2f %s%n ",
                    estudiantes[i], promedios[i], promediosCuali[i]);   
        }
        tcl.close();
    }
}

/**
 * *
 * EVIDENCIA DEL RUN:
 * run-single:
 run-single:
 Kimberly Gonzalez promedio: 10,00 Promedio Sobresaliente
 Mark Hogan promedio: 10,00 Promedio Sobresaliente
 Teresa Martinez promedio: 9,10 Promedio Sobresaliente
 Julia Johnson promedio: 7,00 Promedio Bueno
 Mark Cook promedio: 6,10 Promedio Bueno
 Jennifer Manning promedio: 4,00 Promedio Regular
 Juan Vasquez promedio: 8,00 Promedio Bueno
 BUILD SUCCESSFUL (total time: 1 second)

 */
