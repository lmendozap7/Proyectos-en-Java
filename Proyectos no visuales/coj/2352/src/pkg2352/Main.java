/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2352;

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
        for (int i = 0; i < casos; i++) {
            int cantidad = entrada.nextInt();
            String[] arreglo = new String[cantidad];
            for (int j = 0; j < cantidad; j++) {
                arreglo[j] = entrada.next();
            }
            int contador = 0;
            for (int j = 0; j < arreglo.length; j++) {
                for (int k = 0; k < arreglo.length; k++) {
                    if (j != k && arreglo[j].length() >= arreglo[k].length()) {
                        if (arreglo[j].startsWith(arreglo[k])) {
                            contador++;
                            break;
                        }
                    }
                }
            }
            if (contador == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

}
