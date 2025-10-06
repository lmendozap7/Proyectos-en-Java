/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1004;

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
        Scanner leer = new Scanner(System.in);
        int casos = leer.nextInt();
        for (int i = 0; i < casos; i++) {
            int fila = leer.nextInt(), col = leer.nextInt();
            boolean hacer = true;
            if (col == fila) {
                if (fila % 2 == 0) {
                    System.out.println('L');
                } else {
                    System.out.println('R');
                }
                hacer = false;
            }
            if (fila < col && hacer) {
                if (fila % 2 == 0 && hacer) {
                    System.out.println('L');
                    hacer = false;
                }
                if (fila % 2 == 1 && hacer) {
                    System.out.println('R');
                    hacer = false;
                }
            }
            if (fila > col && hacer) {
                if (col % 2 == 0 && hacer) {
                    System.out.println('U');
                    hacer = false;
                }
                if (col % 2 == 1 && hacer) {
                    System.out.println('D');
                }
            }
        }
    }

}
