/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1600;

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
            BigInteger base, exponente;
            String[] arreglo;
            while (entrada.ready()) {
                arreglo = entrada.readLine().split(" ");
                if (arreglo[0].equals("0") && arreglo[1].equals("0")) {
                    break;
                }
                base = new BigInteger(arreglo[0]);
                exponente = new BigInteger(arreglo[1]);
                salida.println(base.modPow(exponente, BigInteger.TEN));
            }
        }
    }
    
}
