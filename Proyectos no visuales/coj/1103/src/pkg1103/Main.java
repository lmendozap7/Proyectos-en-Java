package pkg1103;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static final int MAXV = 7490;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int monedas[] = new int[MAXV], i, j, cent[] = {5, 10, 25, 50};
        for (i = 0; i < MAXV; i++) {
            monedas[i] = 1;
        }
        for (i = 0; i < 4; i++) {
            for (j = cent[i]; j < MAXV; j++) {
                monedas[j] += monedas[j - cent[i]];
            }
        }
        while (entrada.hasNext()) {
            System.out.println(monedas[entrada.nextInt()]);
        }
    }
}
