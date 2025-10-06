package pkg2358;

import java.math.BigInteger;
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
        BigInteger sobrinos;
        int cantCd;
        while (true) {
            sobrinos = entrada.nextBigInteger();
            cantCd = entrada.nextInt();
            if (sobrinos.equals(BigInteger.ZERO) && cantCd == 0) {
                break;
            }
            sobrinos = sobrinos.pow(cantCd);
            System.out.println(sobrinos);
        }
    }

}
