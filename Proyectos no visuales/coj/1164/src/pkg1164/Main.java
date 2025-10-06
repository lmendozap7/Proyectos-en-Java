/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1164;

import java.math.BigInteger;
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
        String numero1, numero2;
        while (true) {
            numero1 = entrada.next();
            numero2 = entrada.next();
            if (numero1.equals(numero2) && numero1.equals("*")) {
                break;
            }
            BigInteger num1 = new BigInteger(numero1, 17);
            BigInteger num2 = new BigInteger(numero2, 17);
            if (num1.compareTo(num2) < 0) {
                System.out.println("<");
            }
            if (num1.compareTo(num2) > 0) {
                System.out.println(">");
            }
            if (num1.compareTo(num2) == 0) {
                System.out.println("=");
            }
        }
    }
}
