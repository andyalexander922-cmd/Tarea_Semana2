package ejercicio5;

import java.util.Scanner;

public class ej5 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n, m;

        System.out.print("Ingrese cantidad de articulos: ");
        n = teclado.nextInt();

        System.out.print("Ingrese cantidad de sucursales: ");
        m = teclado.nextInt();

        double precios[][] = new double[n][m];
        int ventas[][] = new int[n][m];

        System.out.println("\n---- INGRESO DE PRECIOS ----");

        for (int j = 0; j < m; j++) {

            System.out.println("\nSucursal " + (j + 1));

            for (int i = 0; i < n; i++) {

                System.out.print("Precio articulo " + (i + 1) + ": ");

                precios[i][j] = teclado.nextDouble();
            }
        }

        System.out.println("\n---- INGRESO DE CANTIDADES VENDIDAS ----");

        for (int j = 0; j < m; j++) {

            System.out.println("\nSucursal " + (j + 1));

            for (int i = 0; i < n; i++) {

                System.out.print("Cantidad articulo " + (i + 1) + ": ");

                ventas[i][j] = teclado.nextInt();
            }
        }

        System.out.println("\n---- TOTAL DE VENTAS POR ARTICULO ----");

        for (int i = 0; i < n; i++) {

            double totalArticulo = 0;

            for (int j = 0; j < m; j++) {

                totalArticulo += precios[i][j] * ventas[i][j];
            }

            System.out.println("Articulo " + (i + 1) + ": $" + totalArticulo);
        }

        System.out.println("\n---- TOTAL DE VENTAS POR SUCURSAL ----");

        for (int j = 0; j < m; j++) {

            double totalSucursal = 0;

            for (int i = 0; i < n; i++) {

                totalSucursal += precios[i][j] * ventas[i][j];
            }

            System.out.println("Sucursal " + (j + 1) + ": $" + totalSucursal);
        }

        teclado.close();
    }
}