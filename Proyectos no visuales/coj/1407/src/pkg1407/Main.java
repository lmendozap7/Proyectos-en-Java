/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1407;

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
        BigDecimal total, tieneMas, calculo;
        for (int i = 0; i < 10; i++) {
            total = entrada.nextBigDecimal();
            tieneMas = entrada.nextBigDecimal();
            calculo = total.subtract(tieneMas).divide(BigDecimal.valueOf(2));
            System.out.println(calculo.add(tieneMas));
            System.out.println(calculo);
        }
    }

}
