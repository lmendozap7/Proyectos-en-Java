package pkg1905;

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
        int cantCasos = Integer.parseInt(entrada.nextLine());
        String[] arreglo;
        for (int i = 0; i < cantCasos; i++) {
            arreglo = entrada.nextLine().split(" ");
            System.out.print(arreglo[0].substring(0, 2));
            for (int j = arreglo.length - 1; j > 0; j--) {
                if (j != 1) {
                    System.out.print(arreglo[j] + "*");
                } else {
                    System.out.print(arreglo[j]);
                }
            }
            System.out.println(arreglo[0].substring(2, 4));
        }
    }
}
