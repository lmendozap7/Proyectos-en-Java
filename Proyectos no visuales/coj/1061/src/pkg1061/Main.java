/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1061;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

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
        Set<Integer> aliceSinDups = new HashSet<>();
        Set<Integer> bettySinDups = new HashSet<>();
        while (true) {
            int alice = entrada.nextInt();
            int betty = entrada.nextInt();
            if (alice == 0 && betty == 0) {
                break;
            }
            for (int i = 0; i < alice; i++) {
                aliceSinDups.add(entrada.nextInt());
            }
            for (int i = 0; i < betty; i++) {
                bettySinDups.add(entrada.nextInt());
            }
            Set<Integer> diferenciaAlice = new HashSet<>(aliceSinDups);
            diferenciaAlice.removeAll(bettySinDups);
            Set<Integer> diferenciaBetty = new HashSet<>(bettySinDups);
            diferenciaBetty.removeAll(aliceSinDups);
            if (diferenciaAlice.size() == diferenciaBetty.size()) {
                System.out.println(diferenciaAlice.size());
            }
            if (diferenciaAlice.size() < diferenciaBetty.size()) {
                System.out.println(diferenciaAlice.size());
            }
            if (diferenciaAlice.size() > diferenciaBetty.size()) {
                System.out.println(diferenciaBetty.size());
            }
            aliceSinDups.removeAll(aliceSinDups);
            bettySinDups.removeAll(bettySinDups);
        }
    }
}
