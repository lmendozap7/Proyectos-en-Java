package pkg1979;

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
        int dia = entrada.nextInt();
        int hora = entrada.nextInt();
        int minuto = entrada.nextInt();
        if (11 <= dia && dia <= 14 && 0 <= hora && hora <= 23 && 0 <= minuto && minuto <= 59) {
            if ((dia - 11) * 1440 + (hora - 11) * 60 + minuto - 11 < 0) {
                System.out.println("-1");
            } else {
                System.out.println((dia - 11) * 1440 + (hora - 11) * 60 + minuto - 11);
            }
        }
    }

}
