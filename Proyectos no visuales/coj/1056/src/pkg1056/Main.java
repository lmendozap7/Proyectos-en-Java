package pkg1056;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param n
     * @param base
     * @return
     */
    public static boolean esPalindrome(int n, int base) {
        int aux[] = new int[500], l = 0;
        while (n != 0) {
            aux[l++] = n % base;
            n /= base;
        }
        for (int i = 0, j = l - 1; i <= j; i++, j--) {
            if (aux[i] != aux[j]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numeros, inicio;
        while (entrada.hasNext()) {
            numeros = entrada.nextInt();
            inicio = entrada.nextInt();
            for (int i = inicio + 1; i < Integer.MAX_VALUE; i++) {
                for (int j = 2, contador = 0; j <= 10; j++) {
                    if (esPalindrome(i, j)) {
                        contador++;
                    }
                    if (contador == 2) {
                        numeros--;
                        System.out.println(i);
                        break;
                    }
                }
                if (numeros == 0) {
                    break;
                }
            }
        }

    }
}
