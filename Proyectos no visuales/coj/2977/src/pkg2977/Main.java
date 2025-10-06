package pkg2977;

import java.util.ArrayList;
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
        int numCamas;
        String cadena;
        ArrayList<Character> camas = new ArrayList<>();
        ArrayList<Character> idas = new ArrayList<>();
        while (true) {
            numCamas = entrada.nextInt();
            if (numCamas == 0) {
                break;
            }
            cadena = entrada.next();
            for (int i = 0; i < cadena.length(); i++) {
                if (camas.size() < numCamas) {
                    if (camas.contains(cadena.charAt(i))) {
                        camas.remove(camas.indexOf(cadena.charAt(i)));
                    } else {
                        camas.add(cadena.charAt(i));
                    }
                } else {
                    if (camas.contains(cadena.charAt(i))) {
                        camas.remove(camas.indexOf(cadena.charAt(i)));
                    } else {
                        if (!idas.contains(cadena.charAt(i))) {
                            idas.add(cadena.charAt(i));
                        }
                    }
                }
            }
            if (idas.isEmpty()) {
                System.out.println("All customers tanned successfully.");
            } else {
                System.out.println(idas.size() + " customer(s) walked away.");
            }
            camas.clear();
            idas.clear();
        }
    }
}
