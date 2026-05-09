package ejercicio8;

public class operarios {

    String codigo;
    double ausencias;
    int defectuosos;
    int producidos;

    public operarios(String codigo, double ausencias, int defectuosos, int producidos) {
        this.codigo = codigo;
        this.ausencias = ausencias;
        this.defectuosos = defectuosos;
        this.producidos = producidos;
    }

    public int calcularGrado() {

        //condiciones 
        boolean op1 = ausencias <= 3;
        boolean op2 = defectuosos < 300;
        boolean op3 = producidos > 10000;
       
        //tipos de grado de eficicencia 
        if (op1 && op2 && op3) {
            return 20;
        }
        if (op2 && op3) {
            return 15;
        }
        if (op1 && op3) {
            return 13;
        }
        if (op1 && op2) {
            return 12;
        }
        if (op3) {
            return 9;
        }
        if (op2) {
            return 8;
        }
        if (op1) {
            return 7;
        }
        return 5;
    }

    public void mostrarInforme() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Horas Ausencia: " + ausencias);
        System.out.println("Defectuosos: " + defectuosos);
        System.out.println("Producidos: " + producidos);
        System.out.println("GRADO DE EFICIENCIA: " + calcularGrado());
        System.out.println("----------------------------");
    }
}
