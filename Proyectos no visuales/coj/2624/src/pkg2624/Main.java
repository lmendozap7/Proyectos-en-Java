package pkg2624;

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
        int casos = entrada.nextInt(), dias, ciudades, suma, contador;
        int[] diasXciudad;
        for (int i = 0; i < casos; i++) {
            contador = 0;
            suma = 0;
            dias = entrada.nextInt();
            ciudades = entrada.nextInt();
            diasXciudad = new int[ciudades];
            for (int j = 0; j < ciudades; j++) {
                diasXciudad[j] = entrada.nextInt();
            }
            Arrays.sort(diasXciudad);
            for (int j = 0; j < ciudades; j++) {
                suma += diasXciudad[j];
                if (suma <= dias) {
                    contador++;
                } else {
                    break;
                }
            }
            System.out.println(contador);
        }
    }
}
