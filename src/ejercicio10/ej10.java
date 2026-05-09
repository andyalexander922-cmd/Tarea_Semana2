package ejercicio10;

import java.util.ArrayList;
import java.util.Scanner;

public class ej10 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<pedidos> listaPedidos = new ArrayList<>();

        System.out.print("Cuantos pedidos desea registrar?: ");
        int n = Integer.parseInt(teclado.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Registro del Pedido #" + (i + 1) + " ---");
            System.out.print("Nombre del cliente: ");
            String nombre = teclado.nextLine();
            System.out.print("Plato solicitado: ");
            String plato = teclado.nextLine();
            System.out.print("Cantidad: ");
            int cant = Integer.parseInt(teclado.nextLine());
            System.out.print("Precio unitario: ");
            double precio = Double.parseDouble(teclado.nextLine());

            listaPedidos.add(new pedidos(nombre, plato, cant, precio));
            System.out.println("Pedido guardado");
        }

        int opcion;
        do {
            System.out.println("\n---------- MENU DE REPORTES ----------");
            System.out.println("1. Mostrar todos los pedidos e Ingreso Total");
            System.out.println("2. Mostrar el pedido de mayor valor");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    double ingresoTotal = 0;
                    System.out.println("\n--- LISTADO DE PEDIDOS ---");
                    for (pedidos p : listaPedidos) {
                        System.out.println(p.toString());
                        ingresoTotal += p.getTotal();
                    }
                    System.out.println(">> INGRESO TOTAL DEL RESTAURANTE: $" + ingresoTotal);
                    break;

                case 2:
                    if (!listaPedidos.isEmpty()) {
                        pedidos mayor = listaPedidos.get(0);
                        for (pedidos p : listaPedidos) {
                            if (p.getTotal() > mayor.getTotal()) {
                                mayor = p;
                            }
                        }
                        System.out.println("\n--- PEDIDO DE MAYOR VALOR ---");
                        System.out.println(mayor.toString());
                    } else {
                        System.out.println("No hay pedidos registrados.");
                    }
                    break;

                case 3:
                    System.out.println("Fin de programa");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 3);
    }
}
