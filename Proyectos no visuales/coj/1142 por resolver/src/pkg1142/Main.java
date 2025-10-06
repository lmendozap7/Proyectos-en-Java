/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1142;

import java.math.BigDecimal;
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
        String salida;
        BigDecimal base;
        int potencia;
        while (entrada.hasNext()) {
            base = entrada.nextBigDecimal();
            potencia = entrada.nextInt();
            salida = base.pow(potencia).stripTrailingZeros().toPlainString();
            if (salida.charAt(0) == '0') {
                System.out.println(salida.substring(1));
            } else {
                System.out.println(salida);
            }
        }
    }
}
