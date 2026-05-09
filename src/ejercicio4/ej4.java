package ejercicio4;

import java.util.Scanner;

public class ej4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("---- Dimensiones Matriz A ----");
        System.out.print("Ingrese el numero de filas: ");
        int filasA = teclado.nextInt();

        System.out.print("Ingrese el numero de columnas: ");
        int columnasA = teclado.nextInt();

        Matriz A = new Matriz(filasA, columnasA);

        System.out.print("Ingrese el numero de filas: ");
        int filasB = teclado.nextInt();

        System.out.println("---- Dimensiones Matriz B ----");
        System.out.print("Ingrese el numero de columnas: ");
        int columnasB = teclado.nextInt();

        Matriz B = new Matriz(filasB, columnasB);
        System.out.println("\nMATRIZ A:");
        A.mostrar();
        System.out.println("\nMATRIZ B:");
        B.mostrar();

        int op;
        do {
            System.out.println("---- Escoja una opcion ----");
            System.out.println("1. Sumar\n2. Restar\n3. Multiplicar\n4. Trasponer\n5. Salir");
            op = teclado.nextInt();

            switch (op) {
                case 1:
                    if (A.getFilas() == B.getFilas() && A.getCols() == B.getCols()) {
                        Matriz.sumar(A, B).mostrar();
                    } else {
                        System.out.println("Error de dimensiones.");
                    }
                    break;
                case 2:
                    if (A.getFilas() == B.getFilas() && A.getCols() == B.getCols()) {
                        Matriz.restar(A, B).mostrar();
                    } else {
                        System.out.println("Error de dimensiones.");
                    }
                    break;
                case 3:
                    if (A.getCols() == B.getFilas()) {
                        Matriz.multiplicar(A, B).mostrar();
                    } else {
                        System.out.println("Error: Columnas de A es diferete a Filas de B.");
                    }
                    break;
                case 4:
                    System.out.println("A traspuesta:");
                    Matriz.trasponer(A).mostrar();
                    System.out.println("B traspuesta:");
                    Matriz.trasponer(B).mostrar();
                    break;
                case 5:
                    System.out.println("Fin del programa");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (op != 5);

    }
}
