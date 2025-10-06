package problema1003;

import java.util.Scanner;
import java.util.ArrayList;

public class Problema1003 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numCasos = entrada.nextInt(), variable, contador = 0;
        ArrayList salida = new ArrayList();
        for (int p = 0; p < numCasos; p++) {
            variable = 0;
            salida.removeAll(salida);
            int numCandidatos = entrada.nextInt();
            int numRegiones = entrada.nextInt();
            int[][] matriz = new int[numRegiones][numCandidatos];
            for (int j = 0; j < numRegiones; j++) {
                for (int k = 0; k < numCandidatos; k++) {
                    matriz[j][k] = entrada.nextInt();
                }
            }
            for (int j = 0; j < numCandidatos; j++) {
                for (int i = 0; i < numRegiones; i++) {
                    contador += matriz[i][j];
                }
                if (variable == 0) {
                    variable = contador;
                    salida.add(j + 1);

                } else if (contador > variable) {
                    variable = contador;
                    salida.remove(salida.get(0));
                    salida.add(j + 1);

                }
                contador = 0;
            }
            System.out.println(salida.get(0));
        }
    }
}
