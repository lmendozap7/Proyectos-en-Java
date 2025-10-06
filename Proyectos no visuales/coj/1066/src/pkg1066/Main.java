package pkg1066;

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
        int casos = entrada.nextInt();
        double radio, angCentral, lado, lado2;
        double lados;
        for (int i = 0; i < casos; i++) {
            radio = entrada.nextDouble();
            lados = entrada.nextInt();
            angCentral = 360 / lados;
            lado = 2 * radio * Math.sin(Math.toRadians(angCentral / 2));
            lado2 = 2 * radio * Math.tan(Math.toRadians(angCentral / 2));
            System.out.printf("%.4f %.4f%n", lado * lados, lado2 * lados);
        }
    }
}
