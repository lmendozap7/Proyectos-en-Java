/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3338;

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
        String mensaje, codigo;
        String alfabeto = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        for (int i = 1; i <= casos; i++) {
            mensaje = entrada.nextLine();
            codigo = entrada.nextLine();
            System.out.print(i + " ");
            for (int j = 0; j < mensaje.length(); j++) {
                if (alfabeto.contains(String.valueOf(mensaje.charAt(j)))) {
                    System.out.print(codigo.charAt(alfabeto.indexOf(mensaje.charAt(j))));
                } else {
                    System.out.print(mensaje.charAt(j));
                }
            }
            System.out.println("");
        }
    }

}
