/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2645;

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
        int base, sumaDigitos, longitud;
        BigInteger numero;
        String cadena;
        while (true) {
            base = entrada.nextInt();
            if (base == 0) {
                break;
            } else {
                sumaDigitos = 0;
                cadena=entrada.next();
                numero = new BigInteger(cadena, base);
                longitud = cadena.length();
                for (int i = 0; i < longitud; i++) {
                    sumaDigitos += Integer.valueOf(String.valueOf(cadena.charAt(i)));
                }
                if (numero.remainder(new BigInteger(Integer.toString(sumaDigitos, base), base)).equals(BigInteger.ZERO)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }
    }

}
