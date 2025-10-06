package factorial;

import java.util.Scanner;

public class Factorial {

    static int factorial(int numero) {
        if (numero == 0) {
            return 1;
        } else {
            return factorial(numero - 1) * numero;

        }
    }

    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.println("Entre un número: ");
        int prueba = miScanner.nextInt();
        System.out.println(factorial(prueba));
    }
}
