/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2863;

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
        BigInteger a = entrada.nextBigInteger();
        String signo = entrada.next();
        BigInteger b = entrada.nextBigInteger();
        switch (signo) {
            case "+":
                System.out.println(a.add(b));
                break;
            case "-":
                System.out.println(a.subtract(b));
                break;
            case "*":
                System.out.println(a.multiply(b));
                break;
            case "/":
                System.out.println(a.divide(b));
                break;
            case "%":
                System.out.println(a.remainder(b));
                break;
        }
    }

}
