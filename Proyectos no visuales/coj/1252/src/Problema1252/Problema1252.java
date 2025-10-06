package Problema1252;

import java.util.Scanner;

public class Problema1252 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String cambio = entrada.nextLine();
        while (true) {
            String completo = entrada.nextLine();
            if (!completo.equals("#")) {
                cambio += "\n".concat(completo);
            } else {
                cambio = cambio.replace("%", "%25");
                cambio = cambio.replace(" ", "%20");
                cambio = cambio.replace("!", "%21");
                cambio = cambio.replace("$", "%24");
                cambio = cambio.replace("(", "%28");
                cambio = cambio.replace(")", "%29");
                cambio = cambio.replace("*", "%2a");
                System.out.println(cambio);
                break;
            }

        }

    }
}
