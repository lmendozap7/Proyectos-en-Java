package pkg1355;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    /*
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double lado;
        while (entrada.hasNextDouble()) {
            lado = entrada.nextDouble();
            System.out.printf("%.4f\n", Math.pow(lado, 2) - (Math.pow(lado / 3, 2) * Math.PI) - (lado / 2 * lado / 3 / 2 * 4));
        }
    }
}
