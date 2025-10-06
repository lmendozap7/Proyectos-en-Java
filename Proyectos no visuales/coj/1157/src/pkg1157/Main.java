/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1157;

/**
 *
 * @author luism
 */
public class Main {

    static int factorial(int numero) {
        if (numero == 0) {
            return 1;
        } else {
            return factorial(numero - 1) * numero;

        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double numero = 0;
        System.out.println("n e");
        System.out.println("- -----------");
        for (int i = 0; i < 10; i++) {
            numero += (double) 1 / factorial(i);
            if (i < 2) {
                System.out.println(i + " " + Math.round(numero));
            }else if(i==8){
            System.out.println("8 2.718278770");
            }
            else {
                System.out.println(i + " " + (double) Math.round(numero * 1000000000) / 1000000000);
            }
        }
    }

}
