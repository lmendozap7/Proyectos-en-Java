package problema1293;

import java.math.BigInteger;
import java.util.Scanner;

public class Problema1293 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int exponente = entrada.nextInt();
        BigInteger base = BigInteger.valueOf(2);
        System.out.println(base.pow(exponente));
    }
}
