/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1326;

import java.util.Scanner;

/**
 *
 * @author luisma
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = Integer.parseInt(entrada.nextLine());
        for (int i = 0; i < casos; i++) {
            int cuenta = Integer.parseInt(entrada.nextLine());
            int transacciones = Integer.parseInt(entrada.nextLine());
            for (int j = 0; j < transacciones; j++) {
                String transaccion = entrada.nextLine();
                if (transaccion.charAt(0) == 'C') {
                    cuenta += Integer.parseInt(transaccion.substring(2));
                } else {
                    cuenta -= Integer.parseInt(transaccion.substring(2));
                }
            }
            System.out.println(cuenta);
        }
    }

}
