package ejercicio7;

import java.util.Scanner;
public class ej7 {
     
   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int estudiantes;

        System.out.print("Ingrese la cantidad de estudiantes: ");
        estudiantes = sc.nextInt();

        int materias = 8;

        int codigo[] = new int[estudiantes];
        double notas[][] = new double[estudiantes][materias];

        System.out.println("\nINGRESO DE INFORMACION");
        for (int i = 0; i < estudiantes; i++) {

            System.out.print("\nIngrese codigo del estudiante: ");
            codigo[i] = sc.nextInt();

            for (int j = 0; j < materias; j++) {
                System.out.print("Ingrese nota de la materia "
                        + (j + 1) + ": ");
                notas[i][j] = sc.nextDouble();
            }
        }

        System.out.println("\nPROMEDIO POR ESTUDIANTE");
        double mayorPromedio = 0;
        int codigoMayor = 0;
        for (int i = 0; i < estudiantes; i++) {
            double suma = 0;
            for (int j = 0; j < materias; j++) {
                suma += notas[i][j];
            }
            double promedio = suma / materias;
            System.out.println("Estudiante "
                    + codigo[i]
                    + " promedio: "
                    + promedio);

            if (promedio > mayorPromedio) {

                mayorPromedio = promedio;
                codigoMayor = codigo[i];
            }
        }

        System.out.println("\nPROMEDIO POR MATERIA");
        for (int j = 0; j < materias; j++) {
            double sumaMateria = 0;
            for (int i = 0; i < estudiantes; i++) {
                sumaMateria += notas[i][j];
            }

            double promedioMateria = sumaMateria / estudiantes;
            System.out.println("Materia "
                    + (j + 1)
                    + " promedio: "
                    + promedioMateria);
        }

        System.out.println("\nESTUDIANTE CON MAYOR PROMEDIO");
        System.out.println("Codigo: " + codigoMayor);
        System.out.println("Promedio: " + mayorPromedio);
        System.out.println("\nESTUDIANTES APROBADOS POR MATERIA");

        for (int j = 0; j < materias; j++) {
            int aprobados = 0;
            for (int i = 0; i < estudiantes; i++) {
                if (notas[i][j] >= 7 && notas[i][j] <= 10) {
                    aprobados++;
                }
            }
            System.out.println("Materia "
                    + (j + 1)
                    + ": " + aprobados
                    + " aprobados");
        }

        System.out.println("\nESTUDIANTES REPROBADOS POR MATERIA");
        for (int j = 0; j < materias; j++) {
            int reprobados = 0;
            for (int i = 0; i < estudiantes; i++) {
                if (notas[i][j] < 7) {
                    reprobados++;
                }
            }
            System.out.println("Materia "
                    + (j + 1)
                    + ": " + reprobados
                    + " reprobados");
        }
    }
}
