/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2752;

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
        int cantidad = entrada.nextInt();
        List<String> nombres = new ArrayList<>();
        List<Integer> numeros = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            nombres.add(entrada.next());
            numeros.add(entrada.nextInt());
        }
        System.out.println("FOREVER ALONE ones:");
        for (int i = 0; i < nombres.size(); i++) {
            if (!numeros.contains(-numeros.get(i))) {
                System.out.println(nombres.get(i));
            }
        }
    }

}
