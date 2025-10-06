package pkg1762;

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
        String horizontal = entrada.next(), vertical = entrada.next();
        int indice = 0, indice2;
        int longHorizontal = horizontal.length();
        int longVertical = vertical.length();
        for (int i = 0; i < longHorizontal; i++) {
            if (vertical.contains(String.valueOf(horizontal.charAt(i)))) {
                indice = i;
                break;
            }
        }
        indice2 = vertical.indexOf(String.valueOf(horizontal.charAt(indice)));
        for (int i = 0; i < indice2; i++) {
            for (int j = 0; j < longHorizontal; j++) {
                if (j == indice) {
                    System.out.print(vertical.charAt(i));
                } else {
                    System.out.print(".");
                }
            }
            System.out.println("");
        }
        System.out.println(horizontal);
        for (int i = indice2 + 1; i < longVertical; i++) {
            for (int j = 0; j < longHorizontal; j++) {
                if (j == indice) {
                    System.out.print(vertical.charAt(i));
                } else {
                    System.out.print(".");
                }
            }
            System.out.println("");
        }
    }
}
