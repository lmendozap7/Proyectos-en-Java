/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2975;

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
        int paginas, paginaTomada, pag1, pag2, pag3, pag4;
        List<Integer> periodico = new ArrayList<>(1000);
        while (entrada.hasNextInt()) {
            paginas = entrada.nextInt();
            if (paginas == 0) {
                break;
            }
            paginaTomada = entrada.nextInt();
            for (int i = 1; i <= paginas; i++) {
                periodico.add(i);
            }
            while (true) {
                pag1 = periodico.remove(0);
                pag2 = periodico.remove(0);
                pag4 = periodico.remove(periodico.size() - 1);
                pag3 = periodico.remove(periodico.size() - 1);
                if (paginaTomada == pag1) {
                    System.out.printf("%d %d %d\n", pag2, pag3, pag4);
                    break;
                }
                if (paginaTomada == pag2) {
                    System.out.printf("%d %d %d\n", pag1, pag3, pag4);
                    break;
                }
                if (paginaTomada == pag3) {
                    System.out.printf("%d %d %d\n", pag1, pag2, pag4);
                    break;
                }
                if (paginaTomada == pag4) {
                    System.out.printf("%d %d %d\n", pag1, pag2, pag3);
                    break;
                }
            }
            periodico.clear();
        }
    }

}
