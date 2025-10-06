/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2237;

import java.util.ArrayList;
import java.util.List;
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
        int casos = Integer.parseInt(entrada.nextLine());
        List<String> lista = new ArrayList<>();
        System.out.println("Lista de Usuarios del Congreso FEU:");
        for (int i = 1; i <= casos; i++) {
            String arreglo[] = entrada.nextLine().split(" ");
            if (arreglo.length == 4) {
                String usuario = String.valueOf(arreglo[0].charAt(0)).concat(String.valueOf(arreglo[1].charAt(0))).concat(arreglo[2]).toLowerCase();
                if (!lista.contains(usuario)) {
                    lista.add(usuario);
                } else {
                    usuario = String.valueOf(arreglo[0].charAt(0)).concat(String.valueOf(arreglo[1].charAt(0))).concat(arreglo[3]).toLowerCase();
                    lista.add(usuario);
                }
            }
            if (arreglo.length == 3) {
                String usuario = String.valueOf(arreglo[0].charAt(0)).concat(arreglo[1]).toLowerCase();
                if (!lista.contains(usuario)) {
                    lista.add(usuario);
                } else {
                    lista.add(String.valueOf(arreglo[0].charAt(0)).concat(arreglo[2]).toLowerCase());
                }
            }

            System.out.println("user" + i + ": " + lista.get(i - 1));

        }
    }
}
