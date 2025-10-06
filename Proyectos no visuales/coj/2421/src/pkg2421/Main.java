package pkg2421;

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
        int asteroides, indice;
        double distanciaMenor, disTemp;
        int xNave, yNave, xAsteroide, yAsteroide, radio;
        while (true) {
            indice = 0;
            distanciaMenor = Integer.MAX_VALUE;
            asteroides = entrada.nextInt();
            if (asteroides == 0) {
                break;
            }
            xNave = entrada.nextInt();
            yNave = entrada.nextInt();
            for (int i = 1; i <= asteroides; i++) {
                xAsteroide = entrada.nextInt();
                yAsteroide = entrada.nextInt();
                radio = entrada.nextInt();
                disTemp = Math.sqrt(Math.pow(Math.abs(xAsteroide - xNave), 2) + Math.pow(Math.abs(yAsteroide - yNave), 2)) - radio;
                if (disTemp < distanciaMenor) {
                    distanciaMenor = disTemp;
                    indice = i;
                }
            }
            System.out.println(indice);
        }
    }
}
