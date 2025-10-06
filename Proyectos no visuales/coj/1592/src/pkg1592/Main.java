package pkg1592;

import java.math.BigInteger;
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
        BigInteger num1, num2;
        for (int i = 0; i < casos; i++) {
            num1 = new BigInteger(entrada.next());
            num2 = new BigInteger(entrada.next());
            System.out.println(num1.multiply(num2));
        }
    }
}
