package pkg1244;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        while (true) {
            String linea = entrada.nextLine();
            int cantEspacios = 0;
            for (int i = 0; i < linea.length(); i++) {
                if (" ".equals(linea.substring(i, i + 1))) {
                    cantEspacios++;
                }
            }
            int contador = 0;
            if (!linea.equals("*")) {
                for (int i = 0; i < linea.length(); i++) {
                    if (linea.substring(0, 1).equalsIgnoreCase(linea.substring(i, i + 1)) && (i != 0 && " ".equals(linea.substring(i - 1, i)))) {
                        contador++;
                    }
                }
                if (cantEspacios == contador /*&& cantEspacios != 0 && contador != 0*/) {
                    System.out.println("Y");
                } else {
                    System.out.println("N");

                }
            } else {
                break;
            }

        }
    }

}
