package problema1023;

import java.util.Scanner;

public class Problema1023 {

    public static void main(String[] args) {
        float suma = 0;
        Scanner entrada = new Scanner(System.in);
        for (int i = 0; i < 12; i++) {
            suma += entrada.nextFloat();
        }
        float promedio = (suma) / 12;
        System.out.printf("$%.2f", promedio);
    }

}
