public class NumeroMayor {
    public static void main(String[] args) {
        int a = 104;
        int b = 124;
        int c = 68;
        int mayor;
        if (a >= b) {
            if (a >= c) {
                mayor = a;
            } else {
                mayor = c;
            }
        } else {
            if (b >= c) {
                mayor = b;
            } else {
                mayor = c;
            }
        }
        System.out.println("El numero mayor de los tres es: " + mayor);
    }
}