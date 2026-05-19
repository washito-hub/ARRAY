/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.arreglosjava;

/**
 *
 * @author BRANDON
 */
import java.util.Scanner;

/**
 * Programa para realizar operaciones básicas con arreglos
 * - Llenar dos arreglos
 * - Suma, resta y multiplicación elemento a elemento
 * - Mostrar resultados
 */
public class ArreglosJava {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Declaración de arreglos
        int[] arreglo1 = new int[5];
        int[] arreglo2 = new int[5];
        int[] suma = new int[5];
        int[] resta = new int[5];
        int[] multiplicacion = new int[5];

        // Llenar primer arreglo
        System.out.println("=== 1ER ARREGLO ===");
        for (int i = 0; i < arreglo1.length; i++) {
            System.out.print("Ingresa el valor [" + (i + 1) + "]: ");
            arreglo1[i] = teclado.nextInt();
        }

        // Llenar segundo arreglo
        System.out.println("\n=== 2DO ARREGLO ===");
        for (int i = 0; i < arreglo2.length; i++) {
            System.out.print("Ingresa el valor [" + (i + 1) + "]: ");
            arreglo2[i] = teclado.nextInt();
        }

        // Operaciones elemento a elemento
        for (int i = 0; i < arreglo1.length; i++) {
            suma[i] = arreglo1[i] + arreglo2[i];
            resta[i] = arreglo1[i] - arreglo2[i];
            multiplicacion[i] = arreglo1[i] * arreglo2[i];
        }

        // Mostrar resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("\nPrimer Arreglo:");
        mostrarArreglo(arreglo1);

        System.out.println("\nSegundo Arreglo:");
        mostrarArreglo(arreglo2);

        System.out.println("\nSuma de Arreglos:");
        mostrarArreglo(suma);

        System.out.println("\nResta de Arreglos:");
        mostrarArreglo(resta);

        System.out.println("\nMultiplicación de Arreglos:");
        mostrarArreglo(multiplicacion);

        teclado.close();
    }

    /**
     * Método para mostrar un arreglo en pantalla
     */
    public static void mostrarArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + " ");
        }
        System.out.println(); // Salto de línea al final
    }
}