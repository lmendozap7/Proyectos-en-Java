/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1417;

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
        BigDecimal altura;
        int salto;
        while (entrada.hasNextBigDecimal()) {
            altura = entrada.nextBigDecimal();
            if (altura.equals(BigDecimal.ZERO)) {
                break;
            }
            if (altura.compareTo(BigDecimal.ZERO) > 0) {
                System.out.printf("Starting height: %.5f meter(s)%n", altura);
                salto = 1;
                while (altura.compareTo(BigDecimal.valueOf(0.001)) > 0) {
                    altura = altura.divide(BigDecimal.valueOf(2));
                    System.out.printf("Bounce #%d: %.10f meters%n", salto, altura);
                    salto++;
                }
            }
            if (!entrada.hasNext("0")) {
                System.out.println("");
            }
        }
    }
}
