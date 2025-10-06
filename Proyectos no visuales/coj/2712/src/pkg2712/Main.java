/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2712;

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
        int personas = Integer.parseInt(entrada.nextLine());
        String[] apellidos = new String[personas];
        for (int i = 0; i < personas; i++) {
            String nombre = entrada.nextLine();
            apellidos[i] = nombre.substring(nombre.indexOf(" "));
        }
        int contador = 0;
        int buscar = Integer.parseInt(entrada.nextLine());
        for (int i = 0; i < buscar; i++) {
            String paraComparar = entrada.nextLine();
            for (String apellido : apellidos) {
                if (paraComparar.substring(paraComparar.indexOf(" ")    ).equals(apellido)) {
                    contador++;
                }
            }
            System.out.println(contador);
            contador = 0;
        }
    }

}
