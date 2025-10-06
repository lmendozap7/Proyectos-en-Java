package pkg1330;

import java.util.Arrays;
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
        String[] bebidas = {"ABSINTH", "BEER", "BRANDY", "CHAMPAGNE", "GIN", "RUM", "SAKE", "TEQUILA", "VODKA", "WHISKEY", "WINE"};
        int casos = entrada.nextInt();
        int personas, contador;
        String caso;
        for (int i = 0; i < casos; i++) {
            personas = entrada.nextInt();
            contador = 0;
            for (int j = 0; j < personas; j++) {
                caso = entrada.next();
                if (!Character.isDigit(caso.charAt(0))) {
                    if (Arrays.binarySearch(bebidas, caso) >= 0) {
                        contador++;
                    }
                } else if (Integer.parseInt(caso) < 18) {
                    contador++;
                }
            }
            System.out.println(contador);
        }
    }
}
