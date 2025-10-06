package pkg1841;

import java.util.Arrays;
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
        int casos = entrada.nextInt();
        int cantSoldM, cantSoldJ;
        int[] fuerzasSoldM;
        int[] fuerzasSoldJ;
        int sumaM, sumaJ;
        for (int i = 0; i < casos; i++) {
            sumaJ = 0;
            sumaM = 0;
            cantSoldM = entrada.nextInt();
            cantSoldJ = entrada.nextInt();
            fuerzasSoldM = new int[cantSoldM];
            fuerzasSoldJ = new int[cantSoldJ];
            for (int j = 0; j < cantSoldM; j++) {
                fuerzasSoldM[j] = entrada.nextInt();
                sumaM += fuerzasSoldM[j];
            }
            for (int j = 0; j < cantSoldJ; j++) {
                fuerzasSoldJ[j] = entrada.nextInt();
                sumaJ += fuerzasSoldJ[j];
            }
            Arrays.sort(fuerzasSoldJ);
            Arrays.sort(fuerzasSoldM);
            boolean bandera = false, band1, band2;

            while (cantSoldJ != 0 && cantSoldM != 0) {
                band1 = band2 = false;
                if (sumaJ > fuerzasSoldM[cantSoldM - 1]) {
                    band1 = true;
                }
                if (sumaM > fuerzasSoldJ[cantSoldJ - 1]) {
                    band2 = true;
                }
                if (band1) {
                    sumaM -= fuerzasSoldM[--cantSoldM];
                }
                if (band2) {
                    sumaJ -= fuerzasSoldJ[--cantSoldJ];
                }
                if (!band2 && !band1) {
                    System.out.println("T " + cantSoldM + " " + cantSoldJ);
                    bandera = true;
                    break;
                }
            }
            if (!bandera) {
                if (cantSoldM == 0) {
                    System.out.println("J " + cantSoldJ);
                } else {
                    System.out.println("M " + cantSoldM);
                }
            }
        }
    }
}
