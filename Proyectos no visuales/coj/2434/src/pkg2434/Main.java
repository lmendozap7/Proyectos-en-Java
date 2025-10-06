/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2434;

/**
 *
 * @author luism
 */
import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static boolean esPrimo(int x) {
        if (x <= 1) {
            return false;
        }
        if (x <= 3) {
            return true;
        }
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        BigInteger salida = BigInteger.ONE;
        int numero;
        while (true) {
            numero = entrada.nextInt();
            if (numero == 0) {
                break;
            }
            for (int i = 2; i <= 50; i++) {
                if (i > numero) {
                    break;
                }
                if (esPrimo(i)) {
                    salida = salida.multiply(BigInteger.valueOf(i));
                }
            }
            System.out.println(salida);
            salida = BigInteger.ONE;
        }
    }
}
