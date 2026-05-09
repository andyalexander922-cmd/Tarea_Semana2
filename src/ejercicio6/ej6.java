package ejercicio6;

import java.util.Scanner;
public class ej6 {
    
       public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int vendedores, anios;

        System.out.print("Ingrese numero de vendedores: ");
        vendedores = teclado.nextInt();

        System.out.print("Ingrese numero de anios: ");
        anios = teclado.nextInt();

        double ventas[][] = new double[vendedores][anios];

        System.out.println("\nINGRESO DE VENTAS");

        for (int i = 0; i < vendedores; i++) {

            for (int j = 0; j < anios; j++) {

                System.out.print("Ventas del vendedor "
                        + (i + 1) + " en el anios "
                        + (j + 1) + ": ");

                ventas[i][j] = teclado.nextDouble();
            }
        }

        System.out.println("\nTOTAL DE VENTAS POR VENDEDOR");

        for (int i = 0; i < vendedores; i++) {

            double totalVendedor = 0;

            for (int j = 0; j < anios; j++) {

                totalVendedor += ventas[i][j];
            }

            System.out.println("Vendedor "
                    + (i + 1) + ": $" + totalVendedor);
        }

        System.out.println("\nTOTAL DE VENTAS POR ANIO");

        for (int j = 0; j < anios; j++) {

            double totalAnio = 0;

            for (int i = 0; i < vendedores; i++) {

                totalAnio += ventas[i][j];
            }

            System.out.println("anio "
                    + (j + 1) + ": $" + totalAnio);
        }

        double totalEmpresa = 0;

        for (int i = 0; i < vendedores; i++) {

            for (int j = 0; j < anios; j++) {

                totalEmpresa += ventas[i][j];
            }
        }

        System.out.println("\nTOTAL GENERAL DE LA EMPRESA: $"
                + totalEmpresa);
    }
}

