/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2734;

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
        int resultado = 0;
        String operacion;
        while (entrada.hasNext()) {
            operacion = entrada.next();
            if (operacion.equals("resta")) {
                resultado -= entrada.nextInt();
            } else {
                resultado += entrada.nextInt();
            }
        }
        System.out.println("resultado: " + resultado);
    }

}
