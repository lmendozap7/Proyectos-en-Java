package pkg2189;

import java.util.Scanner;

/**
 *
 * @author alberto
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double ganar, perder;
        ganar = entrada.nextDouble();
        perder = entrada.nextDouble();
        double resultado = 0;
        int acumulador = 0;
        for (int i = 5; i >= 0; i--) {
            resultado += (i * ganar) - (acumulador * perder);
            acumulador++;
        }
        System.out.printf("%.5f", resultado / 6);
    }
}
