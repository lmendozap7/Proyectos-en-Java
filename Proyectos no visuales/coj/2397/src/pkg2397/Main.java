/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2397;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        int casos = Integer.parseInt(entrada.readLine());
        Calendar calendario1, calendario2;
        String[] fecha, fecha1, fecha2;
        for (int i = 0; i < casos; i++) {
            fecha = entrada.readLine().split(" ");
            fecha1 = fecha[0].split("-");
            fecha2 = fecha[1].split("-");
            if (Arrays.equals(fecha1, fecha2)) {
                System.out.println("0");
                continue;
            }
            calendario1 = new GregorianCalendar(Integer.valueOf(fecha1[0]), Integer.valueOf(fecha1[1]), Integer.valueOf(fecha1[2]));
            calendario2 = new GregorianCalendar(Integer.valueOf(fecha2[0]), Integer.valueOf(fecha2[1]), Integer.valueOf(fecha2[2]));
            System.out.println(Math.abs((calendario1.getTimeInMillis() - calendario2.getTimeInMillis()) / 86400000));
        }
    }
}
