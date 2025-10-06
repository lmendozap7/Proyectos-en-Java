/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1680;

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
        while (entrada.hasNext()) {
            StringBuilder palabra = new StringBuilder(entrada.next());
            String pedazo = entrada.next();
            while (palabra.toString().contains(pedazo)) {
                palabra.delete(palabra.indexOf(pedazo), palabra.indexOf(pedazo) + pedazo.length());
            }
            System.out.println(palabra.toString());
        }
    }
}
