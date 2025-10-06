package pkg1899;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static class equipo implements Comparable<equipo> {

        public int id, cantResueltos, tiempoEmpleado;

        public equipo(int id, int cantResueltos, int tiempoEmpleado) {
            this.id = id;
            this.cantResueltos = cantResueltos;
            this.tiempoEmpleado = tiempoEmpleado;
        }

        @Override
        public int compareTo(equipo o) {
            if (cantResueltos == o.cantResueltos) {
                if (tiempoEmpleado < o.tiempoEmpleado) {
                    return -1;
                }
                if (tiempoEmpleado > o.tiempoEmpleado) {
                    return 1;
                }
            } else {
                if (cantResueltos > o.cantResueltos) {
                    return -1;
                }
                if (cantResueltos < o.cantResueltos) {
                    return 1;
                }
            }
            return 0;
        }

        @Override
        public String toString() {
            return String.valueOf(id) + " " + String.valueOf(cantResueltos) + " " + String.valueOf(tiempoEmpleado);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cantPart = entrada.nextInt();
        int cantPartPorPagina = entrada.nextInt();
        int pag = 1, band = 1;
        equipo[] arreglo = new equipo[cantPart];
        int[] paginas = new int[10000];
        for (int i = 0; i < cantPart; i++) {
            arreglo[i] = new equipo(entrada.nextInt(), entrada.nextInt(), entrada.nextInt());
        }
        Arrays.sort(arreglo);
        for (int i = 0; i < cantPart; i++, band++) {
            paginas[arreglo[i].id] = pag;
            if (band == cantPartPorPagina) {
                band = 0;
                pag++;
            }
        }
        for (int i = 1; i <= cantPart; i++) {
            System.out.println(paginas[i]);
        }
    }

}
