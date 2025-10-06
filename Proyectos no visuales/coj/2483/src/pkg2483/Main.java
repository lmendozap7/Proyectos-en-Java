/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2483;

import java.util.ArrayList;
import java.util.Collections;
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
        List<Integer> primera = new ArrayList<>();
        List<Integer> segunda = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            primera.add(entrada.nextInt());
            segunda.add(entrada.nextInt());
        }
        int primer = 0, segundo = 0;
        for (int i = 0; i < 3; i++) {
            if (Collections.frequency(primera, primera.get(i)) != 2) {
                primer = primera.get(i);
            }
            if (Collections.frequency(segunda, segunda.get(i)) != 2) {
                segundo = segunda.get(i);
            }
        }
        System.out.println(primer + " " + segundo);
    }

}
