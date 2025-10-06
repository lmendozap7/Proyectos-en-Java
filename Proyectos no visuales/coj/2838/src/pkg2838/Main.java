/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2838;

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
        int casos = entrada.nextInt();
        double costo = 0, dinero;
        long kWh = 0;
        for (int i = 0; i < casos; i++) {
            dinero = entrada.nextDouble();
            if (dinero == 0) {
                System.out.println("0");
            } else if (dinero > 0 && dinero <= 9) {
                while (costo <= dinero) {
                    kWh++;
                    costo += 0.09;
                }
            } else if (dinero > 9 && dinero <= 54) {
                kWh = 100;
                costo = 9;
                while (costo <= dinero) {
                    kWh++;
                    costo += 0.3;
                }
            } else if (dinero > 54 && dinero <= 134) {
                kWh = 250;
                costo = 54;
                while (costo <= dinero) {
                    kWh++;
                    costo += 0.4;
                }
            } else if (dinero > 134 && dinero <= 284) {
                kWh = 450;
                costo = 134;
                while (costo <= dinero) {
                    kWh++;
                    costo += 0.6;
                }
            } else if (dinero > 284 && dinero <= 524) {
                kWh = 700;
                costo = 284;
                while (costo <= dinero) {
                    kWh++;
                    costo += 0.8;
                }
            } else if (dinero > 524 && dinero <= 1049) {
                kWh = 1000;
                costo = 524;
                while (costo <= dinero) {
                    kWh++;
                    costo += 1.5;
                }
            } else if (dinero > 1049 && dinero <= 1949) {
                kWh = 1350;
                costo = 1049;
                while (costo <= dinero) {
                    kWh++;
                    costo += 1.8;
                }
            } else if (dinero > 1949 && dinero <= 3949) {
                kWh = 1850;
                costo = 1949;
                while (costo <= dinero) {
                    kWh++;
                    costo += 2;
                }
            } else if (dinero > 3949 && dinero <= 18949) {
                kWh = 2850;
                costo = 3949;
                while (costo <= dinero) {
                    kWh++;
                    costo += 3;
                }
            } else {
                kWh = 7850;
                costo = 18949;
                while (costo <= dinero) {
                    kWh++;
                    costo += 5;
                }
            }
            System.out.println(kWh);
            kWh = 0;
            costo = 0;
        }
    }

}
