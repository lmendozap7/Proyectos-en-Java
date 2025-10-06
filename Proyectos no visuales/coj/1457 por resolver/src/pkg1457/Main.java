/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1457;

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
        int equipos = entrada.nextInt();
        int cantJuegos = entrada.nextInt();
        if (equipos >= 2 && equipos <= 100000 && cantJuegos >= 2 && cantJuegos <= 100000) {
            int sumatoria = 0;
            for (int i = 1; i < equipos; i++) {
                sumatoria += i;
            }
            System.out.println(sumatoria * cantJuegos);
        }
    }

}
