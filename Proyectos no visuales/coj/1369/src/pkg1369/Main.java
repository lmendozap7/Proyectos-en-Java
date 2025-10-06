package pkg1369;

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
        double longitud, areaGrande, areaPeque, distancia;
        int cantPuntos, puntoCorte;
        while (true) {
            longitud = entrada.nextDouble();
            cantPuntos = entrada.nextInt();
            puntoCorte = entrada.nextInt();
            if (longitud == 0 && cantPuntos == 0 && puntoCorte == 0) {
                break;
            }
            areaGrande = longitud * longitud * (Math.sqrt(3) / 4);
            distancia = longitud / cantPuntos;
            areaPeque = ((longitud - (distancia * puntoCorte)) * (distancia * puntoCorte) * Math.sin(Math.toRadians(60))) / 2;
            System.out.println(Math.round(Math.abs(areaGrande - (areaPeque * 3))));
        }
    }
}
