/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1865;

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
        int cantidad = entrada.nextInt();
        String[] codigos = new String[cantidad];
        for (int i = 0; i < codigos.length; i++) {
            codigos[i] = entrada.next();
        }
        int preguntas = entrada.nextInt();
        for (int i = 0; i < preguntas; i++) {
            int contador = 0;
            String parte = entrada.next();
            for (String codigo : codigos) {
                if (codigo.contains(parte)) {
                    for (int j = 0; j <= codigo.length() - parte.length(); j++) {
                        if (codigo.substring(j, j + parte.length()).equals(parte)) {
                            contador++;
                        }
                    }
                }
            }
            System.out.println(contador);
        }
    }
}
