/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3267;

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
        int cantCar, cantADar, restantes;
        while (entrada.hasNextInt()) {
            cantCar = entrada.nextInt();
            cantADar = entrada.nextInt();
            restantes = cantCar % 4;
            if (cantADar > cantCar / 4) {
                System.out.println("-1");
            } else if (restantes % 2 == 0) {
                cantADar = cantCar / 4;
                System.out.println(cantADar + restantes / 2);
            } else {
                cantADar = cantCar / 4;
                System.out.println(cantADar + (restantes + 1) / 2);
            }
        }
    }

}
