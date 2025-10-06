package pkg1411;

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
        int casos = entrada.nextInt(), pruebas, contador;
        String gen, prueba;
        for (int i = 1; i <= casos; i++) {
            System.out.println("Case " + i);
            gen = entrada.next();
            pruebas = entrada.nextInt();
            for (int j = 0; j < pruebas; j++) {
                prueba = entrada.next();
                contador = 0;
                for (int k = 0; k <= gen.length() - prueba.length(); k++) {
                    if (gen.substring(k, k + prueba.length()).equals(prueba)) {
                        contador++;
                    }
                }
                if (contador == 0) {
                    System.out.println("Darwin was right about this creature");
                } else {
                    System.out.println(contador);
                }
            }
        }
    }
}
