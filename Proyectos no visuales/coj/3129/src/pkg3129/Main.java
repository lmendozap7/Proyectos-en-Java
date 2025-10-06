/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3129;

import java.util.ArrayList;
import java.util.List;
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
        List<Integer> par = new ArrayList<>();
        List<Integer> impar = new ArrayList<>();
        for (int i = 1; i <= 1000; i++) {
            if (i % 2 == 0) {
                par.add(i);
            } else {
                impar.add(i);
            }
        }
        for (int i = 0; i < casos; i++) {
            entrada.nextInt();
            String cadena = entrada.next();
            int numero = entrada.nextInt();
            if (cadena.equals("odd")) {
                System.out.println(par.get(numero - 1));
            } else {
                System.out.println(impar.get(numero - 1));                
            }
        }
        
    }
    
}
