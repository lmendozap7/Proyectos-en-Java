package pkg1077;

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
        Scanner in = new Scanner(System.in);
        long min, max, temp, cont, cont1, a, b;
        while (in.hasNextLong()) {
            cont1 = 0;
            a = in.nextInt();
            b = in.nextInt();
            min = Math.min(a, b);
            max = Math.max(a, b);
            for (long i = min; i <= max; i++) {
                cont = 0;
                temp = i;
                while (temp != 1) {
                    if (temp % 2 == 0) {
                        temp /= 2;
                    } else {
                        temp = temp * 3 + 1;
                    }
                    cont++;
                }
                if (cont1 < cont + 1) {
                    cont1 = cont + 1;
                }
            }
            System.out.println(a + " " + b + " " + cont1);
            
        }
    }
}
