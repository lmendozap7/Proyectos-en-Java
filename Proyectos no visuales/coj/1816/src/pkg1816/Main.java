package pkg1816;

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
        int longitud = entrada.nextInt(), preguntas, numero;
        boolean bandera;
        BigInteger[] lista = new BigInteger[longitud];
        for (int i = 0; i < longitud; i++) {
            if (i != 0) {
                lista[i] = lista[i - 1].multiply(BigInteger.valueOf(entrada.nextInt()));
            } else {
                lista[i] = BigInteger.valueOf(entrada.nextInt());
            }
        }
        preguntas = entrada.nextInt();
        for (int i = 0; i < preguntas; i++) {
            bandera = false;
            numero = entrada.nextInt();
            for (int j = 0; j < longitud; j++) {
                if (lista[j].remainder(BigInteger.valueOf(numero)).compareTo(BigInteger.ZERO) == 0) {
                    bandera = true;
                    break;
                }
            }
            if (bandera) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
