package pkg1790;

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
        int cantidad = entrada.nextInt();
        int[] concursos = new int[cantidad];
        int mejor, peor, contador = 0;
        for (int i = 0; i < cantidad; i++) {
            concursos[i] = entrada.nextInt();
        }
        mejor = peor = concursos[0];
        for (int i = 1; i < cantidad; i++) {
            if (concursos[i] > mejor) {
                contador++;
                mejor = concursos[i];
            }
            if (concursos[i] < peor) {
                contador++;
                peor = concursos[i];
            }
        }
        System.out.println(contador);
    }
}
