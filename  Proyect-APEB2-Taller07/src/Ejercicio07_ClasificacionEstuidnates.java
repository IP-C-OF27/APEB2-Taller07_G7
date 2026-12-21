import java.util.Random;
/**
 * Ejercicio 07: El primer ciclo paralelo C, cuenta con 24 estudiantes, de los
 * cuales al finalizar el ciclo, la Dirección de la carrera de Computación a 
 * solicitado las siguientes estadísticas en función a los promedios obtenidos 
 * del ciclo por estudiantes (use 1 arreglo, no matrices, y para el promedio 
 * por estudiante, no ingrese el valor, si se debe autogenerar).

Promedio del ciclo, del paralelo C.
Listado de estudiantes con su nota por encima del promedio.
Listado de estudiantes con su nota por debajo del promedio.
Estudiante con la mejor calificación.
Estudiante con la calificación mas baja.
 * @author Valeria Agreda y Doménica Guamán
 * @version 1.0
 */

public class Ejercicio07_ClasificacionEstuidnates {
    public static void main(String[] args) {
          Random ale = new Random();
          double[] promedios = new double [24];
          double suma = 0, promedio, mayor, menor;
          int i, posMayor =0, posMenor=0;
          for (i = 0; i < promedios.length; i++) {
            promedios[i] = ale.nextInt(101)/10.0;
            suma += promedios [i];
        }
          promedio = suma / promedios.length;
          mayor = promedios[0];
          menor = promedios[0];
          System.out.printf("Promedio del paralelo C: %.2f%n", promedio);
          System.out.println("\nEstudiantes por encima del promedio: ");
          for (i = 0; i < promedios.length; i++) {
            if(promedios[i] > promedio){
                System.out.println("Estudiante " + (i+1) + ": " + promedios[i]);
            }
          }
          System.out.println("\nEstudiantes por debajo del promedio: ");
          for (i = 0; i < promedios.length; i++) {
            if(promedios[i] < promedio){
                System.out.println("Estudiante " + (i+1) + ": " + promedios[i]);
            }
          }
          for (i = 0; i < promedios.length; i++) {
            if(promedios[i] > mayor){
                mayor = promedios[i];
                posMayor = i;
            }
            if(promedios[i] < menor ){
                menor = promedios[i];
                posMenor = i;
            }
        }
         System.out.println("\nMejor calificaión: ");
         System.out.println("Estudiante " + (posMayor + 1) + ": " + mayor);
         System.out.println("\ncalificaión más baja: ");
         System.out.println("Estudiante " + (posMenor + 1) + ": " + menor);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Promedio del paralelo C: 4,09

Estudiantes por encima del promedio: 
Estudiante 1: 5.7
Estudiante 2: 6.1
Estudiante 3: 8.6
Estudiante 9: 9.1
Estudiante 12: 6.2
Estudiante 14: 9.6
Estudiante 17: 4.2
Estudiante 19: 6.4
Estudiante 21: 4.4
Estudiante 22: 8.3
Estudiante 23: 9.4

Estudiantes por debajo del promedio: 
Estudiante 4: 1.9
Estudiante 5: 3.7
Estudiante 6: 3.2
Estudiante 7: 0.6
Estudiante 8: 0.7
Estudiante 10: 0.2
Estudiante 11: 3.3
Estudiante 13: 1.0
Estudiante 15: 0.3
Estudiante 16: 0.1
Estudiante 18: 1.0
Estudiante 20: 2.9
Estudiante 24: 1.2

Mejor calificaión: 
Estudiante 14: 9.6

calificaión más baja: 
Estudiante 16: 0.1
BUILD SUCCESSFUL (total time: 0 seconds)

 */
