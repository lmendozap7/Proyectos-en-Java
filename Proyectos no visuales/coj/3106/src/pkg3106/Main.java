/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3106;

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
        StringBuilder numero = new StringBuilder(entrada.next());
        numero.append(entrada.next());
        String anverso = numero.toString();
        String reverso = numero.reverse().toString();
        if (anverso.equals(reverso)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

}
