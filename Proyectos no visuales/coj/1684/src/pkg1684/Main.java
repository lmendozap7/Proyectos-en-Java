/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1684;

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
        int casos = entrada.nextInt(), numero, acumulador;
        StringBuilder romano = new StringBuilder();
        for (int i = 0; i < casos; i++) {
            numero = entrada.nextInt(2);
            acumulador = 0;
            while (acumulador != numero) {
                if (acumulador + 1000 <= numero) {
                    romano.append('M');
                    acumulador += 1000;
                } else if (acumulador + 900 <= numero) {
                    romano.append("CM");
                    acumulador += 900;
                } else if (acumulador + 500 <= numero) {
                    romano.append('D');
                    acumulador += 500;
                } else if (acumulador + 400 <= numero) {
                    romano.append("CD");
                    acumulador += 400;
                } else if (acumulador + 100 <= numero) {
                    romano.append("C");
                    acumulador += 100;
                } else if (acumulador + 90 <= numero) {
                    romano.append("XC");
                    acumulador += 90;
                } else if (acumulador + 50 <= numero) {
                    romano.append("L");
                    acumulador += 50;
                } else if (acumulador + 40 <= numero) {
                    romano.append("XL");
                    acumulador += 40;
                } else if (acumulador + 10 <= numero) {
                    romano.append('X');
                    acumulador += 10;
                } else if (acumulador + 9 <= numero) {
                    romano.append("IX");
                    acumulador += 9;
                } else if (acumulador + 5 <= numero) {
                    romano.append('V');
                    acumulador += 5;
                } else if (acumulador + 4 <= numero) {
                    romano.append("IV");
                    acumulador += 4;
                } else {
                    romano.append('I');
                    acumulador += 1;
                }
            }
            System.out.println(romano);
            romano.delete(0, romano.length());
        }
    }
}
