import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
        while (continuar) {
            double num1 = 0, num2 = 0;
            boolean valido;
            valido = false;
            while (!valido) {
                System.out.print("Ingrese un número: ");
                if (scanner.hasNextDouble()) {
                    num1 = scanner.nextDouble();
                    valido = true;
                } else {
                    System.out.println("Error. Intente de nuevo.");
                    scanner.next();
                }
            }
            valido = false;
            while (!valido) {
                System.out.print("Ingrese un segundo numero: ");
                if (scanner.hasNextDouble()) {
                    num2 = scanner.nextDouble();
                    valido = true;
                } else {
                    System.out.println("Error. Intente de nuevo.");
                    scanner.next();
                }
            }
            System.out.print("Ingrese la operacion a realizar (+, -, *, /): ");
            char op = scanner.next().charAt(0);
            double resultado = 0;
            boolean operacionValida = true;
            switch (op) {
                case '+':
                    resultado = num1 + num2;
                    break;
                case '-':
                    resultado = num1 - num2;
                    break;
                case '*':
                    resultado = num1 * num2;
                    break;
                case '/':
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        System.out.println("Error: division entre cero.");
                        operacionValida = false;
                    }
                    break;
                default:
                    System.out.println("Operacion no valida.");
                    operacionValida = false;
            }
            if (operacionValida) {
                System.out.println("El resultado es: " + resultado);
            }
            System.out.print("Desea realizar otra operación? (s/n): ");
            char respuesta = scanner.next().toLowerCase().charAt(0);
            if (respuesta != 's') {
                continuar = false;
            }
        }
        System.out.println("saliendo.......");
        scanner.close();
    }
}