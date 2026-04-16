import java.util.Scanner;
public class SistemaEstudiantes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double nota;
        double notaMinima = 17;
        System.out.print("Nota del estudiante: ");
        nota = scanner.nextDouble();
        String resultado = (nota >= notaMinima) ? "Aprueba" : "Reprueba";
        System.out.println("El estudiante: " + resultado);
        scanner.close();
    }
}