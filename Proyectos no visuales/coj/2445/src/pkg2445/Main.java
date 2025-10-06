package pkg2445;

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
        Scanner in = new Scanner(System.in);
        int indice , contador = 0, acumulador = 0;
        char resultado = ' ';
        StringBuilder linea = new StringBuilder(in.next());
        for (int i = 0; i < linea.length(); i++) {
            if (Character.isUpperCase(linea.charAt(i))) {
                indice = i + 1;
                while (Character.isLowerCase(linea.charAt(indice)) || (Character.isUpperCase(linea.charAt(indice)) && Character.compare(linea.charAt(i), linea.charAt(indice)) > 0)) {
                    linea = linea.deleteCharAt(indice);
                    acumulador++;
                    if (indice >= linea.length()) {
                        break;
                    }

                }
            } else {
                indice = i + 1;
                while (Character.compare(linea.charAt(i), linea.charAt(indice)) > 0 && Character.isLowerCase(linea.charAt(indice))) {
                    linea = linea.deleteCharAt(indice);
                    acumulador++;
                    if (indice >= linea.length()) {
                        break;
                    }
                }
            }
            if (contador < acumulador) {
                contador = acumulador;
                resultado = linea.charAt(i);
            } else if (contador == acumulador) {
                contador = acumulador;
                if (Character.compare(linea.charAt(i), resultado) > 0) {
                    resultado = linea.charAt(i);
                }
            }
            acumulador = 0;
        }
        System.out.println(resultado);
    }
}
