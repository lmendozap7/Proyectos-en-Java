/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2634;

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
        int empleados = Integer.parseInt(entrada.nextLine());
        int ene = 0;
        int feb = 0;
        int mar = 0;
        int abr = 0;
        int may = 0;
        int jun = 0;
        int jul = 0;
        int ago = 0;
        int sep = 0;
        int oct = 0;
        int nov = 0;
        int dic = 0;
        for (int i = 0; i < empleados; i++) {
            String[] arreglo = entrada.nextLine().split("/");
            switch (arreglo[1]) {
                case "1":
                    ene++;
                    break;
                case "2":
                    feb++;
                    break;
                case "3":
                    mar++;
                    break;
                case "4":
                    abr++;
                    break;
                case "5":
                    may++;
                    break;
                case "6":
                    jun++;
                    break;
                case "7":
                    jul++;
                    break;
                case "8":
                    ago++;
                    break;
                case "9":
                    sep++;
                    break;
                case "10":
                    oct++;
                    break;
                case "11":
                    nov++;
                    break;
                case "12":
                    dic++;
                    break;
            }
        }
        System.out.println("1 " + ene);
        System.out.println("2 " + feb);
        System.out.println("3 " + mar);
        System.out.println("4 " + abr);
        System.out.println("5 " + may);
        System.out.println("6 " + jun);
        System.out.println("7 " + jul);
        System.out.println("8 " + ago);
        System.out.println("9 " + sep);
        System.out.println("10 " + oct);
        System.out.println("11 " + nov);
        System.out.println("12 " + dic);
    }

}
