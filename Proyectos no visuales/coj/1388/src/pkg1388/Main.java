package pkg1388;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        int casos = Integer.valueOf(entrada.readLine());
        BigInteger base, exponente;
        String[] arreglo;
        for (int i = 0; i < casos; i++) {
            arreglo = entrada.readLine().split(" ");
            base = new BigInteger(arreglo[0]);
            exponente = new BigInteger(arreglo[1]);
            System.out.println(base.modPow(exponente, BigInteger.TEN));
        }
    }

}
