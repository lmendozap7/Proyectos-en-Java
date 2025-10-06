package pkg1847;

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
        int vacas = entrada.nextInt();        
        int[] Xs = new int[vacas];
        int[] Ys = new int[vacas];
        double menor = Double.MAX_VALUE;
        int id1 = 0, id2 = 0, difX, difY;
        for (int i = 0; i < vacas; i++) {
            Xs[i] = entrada.nextInt();
            Ys[i] = entrada.nextInt();
        }
        for (int i = 0; i < vacas; i++) {
            for (int j = 0; j < vacas; j++) {
                if (i != j) {
                    difX = Math.abs(Xs[j] - Xs[i]);
                    difY = Math.abs(Ys[j] - Ys[i]);
                    if (Math.sqrt(Math.pow(difX, 2) + Math.pow(difY, 2)) < menor) {
                        menor = Math.sqrt(Math.pow(difX, 2) + Math.pow(difY, 2));
                        id1 = i + 1;
                        id2 = j + 1;
                    }
                }
            }
        }
        System.out.println(id1 + " " + id2);
    }
}
