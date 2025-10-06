/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1151;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author luism
 */
public class Main {

    static int mcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return mcd(b, a % b);
        }
    }

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        String arreglo[];
        int casos = Integer.parseInt(entrada.readLine()), contador;
        for (int i = 0; i < casos; i++) {
            contador = 0;
            arreglo = entrada.readLine().split(" ");
            int numero = Integer.parseInt(arreglo[0]);
            int inicio = Integer.parseInt(arreglo[1]);
            int fin = Integer.parseInt(arreglo[2]);
            for (int j = inicio; j <= fin; j++) {
                if (mcd(j, numero) == 1) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }
}
