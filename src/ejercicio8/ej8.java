package ejercicio8;

import java.util.Scanner;
public class ej8 {
    
      public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Cuantos operarios desea registrar?: ");
        int num = teclado.nextInt();
        
        for (int i = 1; i <= num; i++) {
            System.out.println("\n--- Registro Operario " + i + " ---");
            System.out.print("Codigo: ");
            String cod = teclado.next();
            System.out.print("Horas de ausencia: ");
            double aus = teclado.nextDouble();
            System.out.print("Pupitres defectuosos: ");
            int def = teclado.nextInt();
            System.out.print("Pupitres producidos: ");
            int prod = teclado.nextInt();
            
            operarios op = new operarios(cod, aus, def, prod);           
            System.out.println("\n--- RESULTADOS ---");
            op.mostrarInforme();
        }
        teclado.close();
    }
}