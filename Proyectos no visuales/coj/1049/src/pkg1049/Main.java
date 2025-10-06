package pkg1049;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero = entrada.nextInt();
        if (numero == 0) {
            System.out.println(1);
        } else if (numero > 0) {
            System.out.println(numero * (numero + 1) / 2);
        } else {
            System.out.println(-1 * (numero * (numero - 1) / 2) + 1);
        }
    }
}
