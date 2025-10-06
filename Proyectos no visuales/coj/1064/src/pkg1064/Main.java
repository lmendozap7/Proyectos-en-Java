package pkg1064;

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
        while (true) {
            int h1 = entrada.nextInt();
            int m1 = entrada.nextInt();
            int h2 = entrada.nextInt();
            int m2 = entrada.nextInt();
            if (h1 == 0 && m1 == 0 && h2 == 0 && m2 == 0) {
                break;
            }
            if (h1 < h2) {
                System.out.println((h2 * 60 + m2) - (h1 * 60 + m1));

            } else if (h1 > h2) {
                int solucion = Math.abs(((24 - h1 + h2) * 60) + m2 - m1);
                System.out.println(solucion);
            } else if (h1 == h2) {
                if (m1 > m2) {
                    int solucion = Math.abs(((24 - h1 + h2) * 60) + m2 - m1);
                    System.out.println(solucion);
                } else {
                    int solucion = Math.abs(m2 - m1);
                    System.out.println(solucion);
                }
            }
        }
    }
}
