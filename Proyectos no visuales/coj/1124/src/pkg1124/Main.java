package pkg1124;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int primo1, primo2, limite, numero;
        while (true) {
            numero = entrada.nextInt();
            if (numero == 0) {
                break;
            }
            primo1 = 0;
            primo2 = 0;
            limite = numero - 3;
            for (int i = 3; i <= limite; i++) {
                if (limite + i == numero && esPrimo(i) && esPrimo(limite)) {
                    primo1 = i;
                    primo2 = limite;
                    break;
                } else {
                    limite--;
                }
            }
            if (primo1 == 0 && primo2 == 0) {
                System.out.println("Goldbach's conjecture is wrong.");
            } else {
                System.out.println(numero + " = " + primo1 + " + " + primo2);
            }
        }
    }

    public static boolean esPrimo(int n) {
        double raiz;
        raiz = Math.sqrt(n);
        for (int i = 2; i <= raiz; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

}
