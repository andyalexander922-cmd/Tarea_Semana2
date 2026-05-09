package ejercicio1;

import java.util.ArrayList;
import java.util.Scanner;

public class ej1 {

      public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        
        System.out.print("Ingrese la cantidad de estudiantes: ");
        int n = teclado.nextInt();
        teclado.nextLine(); // 

        String[] matematica = new String[n];
        String[] ingles = new String[n];

        System.out.println("\n--- Cedulas reprobados en MATEMATICA ---");
        for (int i = 0; i < n; i++) {
            System.out.print("Cedula " + (i + 1) + ": ");
            matematica[i] = teclado.nextLine();
        }

        System.out.println("\n--- Cedulas reprobados en INGLES ---");
        for (int i = 0; i < n; i++) {
            System.out.print("Cedula " + (i + 1) + ": ");
            ingles[i] = teclado.nextLine();
        }

        ArrayList<String> ambas = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matematica[i].equals(ingles[j])) {
                    ambas.add(matematica[i]);
                    break; 
                }
            }
        }

        System.out.println("---- RESULTADOS DE REPROBADOS ----");

        System.out.print("Matematica: ");
        mostrarVector(matematica);

        System.out.print("Ingles:     ");
        mostrarVector(ingles);

        System.out.print("Ambas:      " + ambas);
    }

    public static void mostrarVector(String[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i == arreglo.length - 1 ? "" : ", "));
        }
        System.out.println("]");
    }
}