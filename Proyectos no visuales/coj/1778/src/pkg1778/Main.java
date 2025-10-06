package pkg1778;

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
        double ancho, largo;
        double diagonal, MN, triangulo, altura, trianguloChiquito;
        for (int i = 0; i < casos; i++) {
            ancho = entrada.nextInt();
            largo = entrada.nextInt();
            diagonal = Math.sqrt(ancho * ancho + largo * largo);
            MN = Math.sqrt(Math.pow(diagonal / 2, 2) - Math.pow(largo / 2, 2));
            triangulo = MN * largo / 2;
            altura = Math.sqrt(Math.pow(diagonal / 4, 2) - Math.pow(largo / 4, 2));
            trianguloChiquito = altura * (largo / 2) / 2;
            System.out.printf("%.8f\n", triangulo - trianguloChiquito);
        }
    }
}
