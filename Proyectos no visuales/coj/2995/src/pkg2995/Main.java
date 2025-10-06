/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2995;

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
        String casos = entrada.nextLine();
        for (int i = 0; i < Integer.valueOf(casos); i++) {
            String sonidos = entrada.nextLine();
            String[] arregloSonidos = sonidos.split(" ");
            while (true) {
                String animales = entrada.nextLine();
                if (animales.equals("what does the fox say?")) {
                    break;
                }
                String[] arregloAnimales = animales.split(" ");
                String sonidoAnimal = arregloAnimales[arregloAnimales.length - 1];
                for (int j = 0; j < arregloSonidos.length; j++) {
                    if (arregloSonidos[j].equalsIgnoreCase(sonidoAnimal)) {
                        arregloSonidos[j] = "111";
                    }
                }
            }
            String temporal = "";
            for (int j = 0; j < arregloSonidos.length; j++) {
                if (!arregloSonidos[j].equals("111")) {
                    temporal = temporal.concat(arregloSonidos[j] + " ");
                }

            }
            temporal = temporal.substring(0, temporal.length() - 1);
            System.out.println(temporal);

        }

    }

}
