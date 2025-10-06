/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3268;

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
        String linea = entrada.next();
        //pescado
        String pescado = linea.replaceAll("M", ",");
        pescado = pescado.replaceAll("R", ",");
        String pescados[] = pescado.split(",");
        int mayorPescado = 0;
        int longitudPescado = pescados.length;
        for (int i = 0; i < longitudPescado; i++) {
            mayorPescado = Math.max(mayorPescado, pescados[i].length());
        }
        //leche
        String leche = linea.replaceAll("F", ",");
        leche = leche.replaceAll("R", ",");
        String leches[] = leche.split(",");
        int mayorLeche = 0;
        int longitudLeche = leches.length;
        for (int i = 0; i < longitudLeche; i++) {
            mayorLeche = Math.max(mayorLeche, leches[i].length());
        }
        //ratas
        String rata = linea.replaceAll("F", ",");
        rata = rata.replaceAll("M", ",");
        String ratas[] = rata.split(",");
        int mayorRata = 0;
        int longitudRata = ratas.length;
        for (int i = 0; i < longitudRata; i++) {
            mayorRata = Math.max(mayorRata, ratas[i].length());
        }
        if (mayorRata >= mayorLeche && mayorRata >= mayorPescado) {
            System.out.println(mayorRata + " Rat");
        } else if (mayorLeche > mayorRata && mayorLeche >= mayorPescado) {
            System.out.println(mayorLeche + " Milk");
        } else {
            System.out.println(mayorPescado + " Fish");
        }
    }

}
