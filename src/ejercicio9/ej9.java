package ejercicio9;

import java.util.Scanner;

public class ej9 {

    public static int contadorMed = 0;
    public static final int medicamentos = 100;
    public static inventario[] inventario = new inventario[medicamentos];
    public static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {

            System.out.println("\n---- SISTEMA FARMACIA ----");
            System.out.println("1. Registrar medicamento");
            System.out.println("2. Ver stock bajo minimo");
            System.out.println("3. Calcular valor total");
            System.out.println("4. Registrar venta");
            System.out.println("5. Reporte general");
            System.out.println("6. Salir");
            System.out.print(" Seleccione una opcion: ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    registrar();
                    break;
                case 2:
                    verBajoMinimo();
                    break;
                case 3:
                    calcularTotal();
                    break;
                case 4:
                    vender();
                    break;
                case 5:
                    reporte();
                    break;
                case 6:
                    System.out.println("Fin del programa");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 6);

        teclado.close();
    }

    public static void registrar() {

        if (contadorMed < medicamentos) {

            System.out.print("Nombre: ");
            String nom = teclado.nextLine();

            System.out.print("Stock actual: ");
            int st = teclado.nextInt();

            System.out.print("Stock minimo: ");
            int min = teclado.nextInt();

            System.out.print("Precio unitario: ");
            double pr = teclado.nextDouble();

            teclado.nextLine();

            inventario[contadorMed]
                    = new inventario(nom, st, min, pr);

            contadorMed++;

            System.out.println("Medicamento registrado.");

        } else {

            System.out.println("Inventario lleno.");
        }
    }

    public static void verBajoMinimo() {

        System.out.println("\n---- STOCK BAJO ----");

        for (int i = 0; i < contadorMed; i++) {

            if (inventario[i].getStockActual()
                    < inventario[i].getStockMinimo()) {

                System.out.println(inventario[i]);
            }
        }
    }

    public static void calcularTotal() {
        double total = 0;

        for (int i = 0; i < contadorMed; i++) {

            total += inventario[i].getStockActual()
                    * inventario[i].getPrecioUnitario();
        }
        System.out.println("Valor total inventario: $" + total);
    }

    public static void vender() {

        System.out.print("Nombre medicamento: ");
        String buscar = teclado.nextLine();

        for (int i = 0; i < contadorMed; i++) {
            if (inventario[i].getNombre()
                    .equalsIgnoreCase(buscar)) {

                System.out.print("Cantidad vendida: ");
                int cant = teclado.nextInt();

                teclado.nextLine();

                if (cant <= inventario[i].getStockActual()) {

                    inventario[i].setStockActual(
                            inventario[i].getStockActual() - cant);

                    System.out.println("Venta realizada.");

                } else {

                    System.out.println("No hay suficiente stock.");
                }

                return;
            }
        }

        System.out.println("Medicamento no encontrado.");
    }

    public static void reporte() {
        System.out.println("\n---- REPORTE GENERAL ----");
        for (int i = 0; i < contadorMed; i++) {

            System.out.println(inventario[i]);
        }
    }
}
