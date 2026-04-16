import java.util.Scanner;
public class RecorridoNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int limiteNumeros;
        int i = 0;
        int suma = 0;
        System.out.print("Ingrese el limite de los numeros: ");
        limiteNumeros = scanner.nextInt();
        while (i <= limiteNumeros) {
            if (i % 2 == 0) {
                suma += i;
            }
            i++;
        }
        System.out.println("La suma de los pares es: " + suma);
        scanner.close();
    }
}