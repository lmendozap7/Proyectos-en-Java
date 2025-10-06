/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3110;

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
        Scanner entrada=new Scanner(System.in);
        int exponente=entrada.nextInt();
        BigInteger numero=BigInteger.valueOf(2).pow(exponente);
        System.out.println(numero.add(BigInteger.ONE).multiply(numero.subtract(BigInteger.ONE)).toString(8));
    }
    
}
