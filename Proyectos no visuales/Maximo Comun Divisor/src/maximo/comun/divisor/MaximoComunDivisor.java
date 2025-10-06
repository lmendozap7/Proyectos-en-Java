/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package maximo.comun.divisor;

import java.util.Scanner;

/**
 *
 * @author luisi
 */
public class MaximoComunDivisor {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Entre el primer numero entero mayor que 1:");
        Scanner leer = new Scanner(System.in);
        int priNum = leer.nextInt();
        System.out.println("Entre el segundo numero entero mayor que 1:");
        int segNum = leer.nextInt();
        int divisor = 1;
        int maxComDiv = 1;
        while ((priNum > 1) && (segNum > 1) && (divisor <= priNum) && (divisor <= segNum)) {
            if ((priNum % divisor == 0) && (segNum % divisor == 0)) {
                maxComDiv = divisor;
            }
            divisor++;
        }
        System.out.println("El mayor comun divisor es: " + maxComDiv);

    }

}
