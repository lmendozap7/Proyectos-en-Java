package fibonacci;

import java.util.Scanner;

public class Fibonacci {

    static int fibonacci(int numero) {
        if if (numero <2) {
            return numero;
        } else {
            return fibonacci(numero - 1) + fibonacci(numero - 2);
        }
    }

    public static void main(String[] args) {
        Scanner miScanner = new Scanner(System.in);
        System.out.println("Entre un número: ");
        int prueba = miScanner.nextInt();
        System.out.println(fibonacci(prueba));
    }

}
