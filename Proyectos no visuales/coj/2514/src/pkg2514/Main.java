/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2514;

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
        System.out.println("Tournament: " + entrada.next());
        int cantidad = entrada.nextInt();
        short ra;
        byte k;
        String apellido;
        float w, we, promedio = 0;
        System.out.println("Number of players: " + cantidad + "\nNew ratings:");
        for (int i = 0; i < cantidad; i++) {
            apellido = entrada.next();
            ra = entrada.nextShort();
            w = entrada.nextFloat();
            we = entrada.nextFloat();
            k = entrada.nextByte();
            System.out.println(apellido + " " + Math.round(ra + k * (w - we)));
            promedio += ra;
        }
        System.out.println("Media Elo: " + Math.round(promedio / cantidad));
    }

}
