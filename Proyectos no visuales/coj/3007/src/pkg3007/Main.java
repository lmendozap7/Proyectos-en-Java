package pkg3007;

import java.util.ArrayList;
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
        ArrayList<String> posiciones = new ArrayList<>();
        int posReina, tempReina;
        boolean bandera = false;
        String linea;
        for (int i = 0; i < 8; i++) {
            linea = entrada.next();
            posiciones.add(linea);
        }

        for (int i = 0; i < posiciones.size(); i++) {
            if (bandera) {
                break;
            }
            if (posiciones.get(i).contains("*")) {
                posReina = posiciones.get(i).indexOf(String.valueOf('*'));
                if (posiciones.get(i).lastIndexOf(String.valueOf('*')) == posReina) {
                    for (int j = i + 1; j < posiciones.size(); j++) {
                        tempReina = posiciones.get(j).indexOf(String.valueOf('*'));
                        bandera = bandera || (tempReina == posReina || posReina == tempReina - j + i || posReina == tempReina + j - i);
                        if (bandera) {
                            break;
                        }
                    }
                } else {
                    bandera = true;
                    break;
                }
            } else {
                bandera = true;
                break;
            }
        }
        if (bandera) {
            System.out.println("invalid");
        } else {
            System.out.println("valid");
        }

    }

}
