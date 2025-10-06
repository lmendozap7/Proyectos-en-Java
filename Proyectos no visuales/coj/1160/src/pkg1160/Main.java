package pkg1160;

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
        int casos = entrada.nextInt(), x, y;
        for (int i = 0; i < casos; i++) {
            x = entrada.nextInt();
            y = entrada.nextInt();
            if (x == y || x - y == 2) {
                if (x % 2 != 0) {
                    System.out.println(x + y - 1);
                } else {
                    System.out.println(x + y);
                }
            } else {
                System.out.println("No Number");
            }
        }
    }

}
