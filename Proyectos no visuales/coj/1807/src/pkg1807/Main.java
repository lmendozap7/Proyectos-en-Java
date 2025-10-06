/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1807;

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
        int casos = Integer.parseInt(entrada.nextLine());
        for (int i = 0; i < casos; i++) {
            StringBuilder cadena = new StringBuilder("");
            while (entrada.hasNextLine()) {
                String secuencia = entrada.nextLine();
                if (secuencia.equals("")) {
                    break;
                }
                cadena = cadena.append(secuencia);
            }
            int reconocidos = 0;
            for (int j = 0; j < cadena.length(); j++) {
                if (cadena.charAt(j) != '#') {
                    reconocidos++;
                }
            }
            System.out.println("Efficiency ratio is " + String.valueOf((float) Math.round((float) reconocidos / cadena.length() * 1000) / 10).replace(".0", "") + "%.");
        }
    }
    
}
