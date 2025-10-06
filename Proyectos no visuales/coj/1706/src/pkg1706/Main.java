/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1706;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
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
        try (PrintWriter salida = new PrintWriter(System.out)) {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
            int casos = Integer.valueOf(entrada.readLine());
            BigInteger base, exponente, grande = BigInteger.valueOf(1000000000);
            String[] arreglo;
            for (int i = 0; i < casos; i++) {
                arreglo = entrada.readLine().split(" ");
                base = new BigInteger(arreglo[0]);
                exponente = new BigInteger(arreglo[1]);
                salida.println(base.modPow(exponente, grande));
            }
        }
    }

}
