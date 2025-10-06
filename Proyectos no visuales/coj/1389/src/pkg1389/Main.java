package pkg1389;

import java.util.Scanner;

/**
 *
 * @author alberto
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String cadena = entrada.next();
        StringBuilder temporal, palindromo = new StringBuilder();
        int auxI, auxJ;
        for (int i = 0; i < cadena.length(); i++) {
            for (int j = cadena.length() - 1; j >= 0; j--) {
                if (cadena.charAt(i) == cadena.charAt(j) && i != j) {
                    temporal = new StringBuilder();
                    temporal.append(cadena.charAt(i));
                    auxI = i + 1;
                    auxJ = j - 1;
                    while (auxI < cadena.length() && auxJ > -1 && cadena.charAt(auxI) == cadena.charAt(auxJ)) {
                        temporal.append(cadena.charAt(auxI));
                        auxI++;
                        auxJ--;
                    }
                    if (temporal.length() > palindromo.length()) {
                        palindromo = temporal;
                    }
                }
            }

        }
        System.out.println(palindromo);
    }

}
