package ejercicio3;

import java.util.Scanner; 

public class ej3 {

    public static void main(String[] args) { 
        Scanner teclado = new Scanner(System.in);

        int n;

        System.out.print("Ingrese cantidad de empleados: ");
        n = teclado.nextInt();

        int codigo[] = new int[n];
        String nombre[] = new String[n];

        System.out.println("\nINGRESO DE DATOS");

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese codigo: ");
            codigo[i] = teclado.nextInt();

            teclado.nextLine(); 

            System.out.print("Ingrese nombre: ");
            nombre[i] = teclado.nextLine();
        }

        System.out.print("\nIngrese codigo a buscar: ");
        int buscar = teclado.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < n; i++) {
            if (codigo[i] == buscar) {
                System.out.println("Empleado: " + nombre[i]);
                encontrado = true;
                break; 
            }
        }

        if (!encontrado) {
            System.out.println("Codigo no encontrado");
        }
        
        teclado.close();
    }
}
