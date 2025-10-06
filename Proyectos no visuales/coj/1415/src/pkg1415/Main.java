package pkg1415;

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
        double x, y;
        ArrayList<Double> Xs = new ArrayList<>(10);
        ArrayList<Double> Ys = new ArrayList<>(10);
        String figura;
        boolean bandera;
        while (true) {
            figura = entrada.next();
            if (figura.equals("*")) {
                break;
            }
            for (int i = 0; i < 2; i++) {
                Xs.add(entrada.nextDouble());
                Ys.add(entrada.nextDouble());
            }
        }
        int contador = 1, indice;
        while (true) {
            x = entrada.nextDouble();
            y = entrada.nextDouble();
            if (x == 9999.9 && y == 9999.9) {
                break;
            }
            bandera = false;
            indice = 1;
            for (int i = 0; i < Xs.size() - 1; i += 2, indice++) {
                if (Xs.get(i) < x && x < Xs.get(i + 1)) {
                    if (Ys.get(i) > Ys.get(i + 1)) {
                        if (Ys.get(i + 1) < y && y < Ys.get(i)) {
                            bandera = true;
                            System.out.println("Point " + contador + " is contained in figure " + indice);
                        }
                    } else {
                        if (Ys.get(i) < y && y < Ys.get(i + 1)) {
                            bandera = true;
                            System.out.println("Point " + contador + " is contained in figure " + indice);
                        }
                    }
                }
            }
            if (!bandera) {
                System.out.println("Point " + contador + " is not contained in any figure");
            }
            contador++;
        }
    }
}
