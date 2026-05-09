package ejercicio2;

import java.util.Scanner;

public class ej2 {

   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[] vector = new int[20];
        System.out.print("Vector Original: ");
        for (int i = 0; i < 20; i++) {          
            vector[i] = (int)(Math.random() * 50) + 1; 
            System.out.print("[" + vector[i] + "] ");
        }

        System.out.print("\n\nIngrese un numero para buscar: ");
        int numeroBusqueda = scanner.nextInt();
        int posicionEncontrada = -1;
        
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] == numeroBusqueda) {
                posicionEncontrada = i;
                break; 
            }
        }
        
        if (posicionEncontrada != -1) {
            System.out.println("El numero se encuentra en el indice: " + posicionEncontrada);
        } else {
            System.out.println("El numero no existe en el vector.");
        }

        int[] vectorImpar = new int[10];
        int j = 0;
        System.out.print("\nVector de indices impares: ");
        for (int i = 0; i < vector.length; i++) {
            if (i % 2 != 0) { 
                vectorImpar[j] = vector[i];
                System.out.print("[" + vectorImpar[j] + "] ");
                j++;
            }
        }

        int contadorMayores = 0;
        for (int i = 0; i < vectorImpar.length; i++) {
            if (vectorImpar[i] > 20) {
                contadorMayores++;
            }
        }
        System.out.println("\n\nElementos mayores a 20 en el segundo vector: " + contadorMayores);
    }
}