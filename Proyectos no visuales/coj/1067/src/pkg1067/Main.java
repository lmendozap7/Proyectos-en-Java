/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1067;

import java.util.ArrayList;
import java.util.List;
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
        List<Integer> listaMay = new ArrayList<>();
        List<Integer> listaMen = new ArrayList<>();
        boolean error;
        while (true) {
            int numero = Integer.parseInt(entrada.nextLine());
            if (numero == 0) {
                break;
            }
            String cadena = entrada.nextLine();
            if (cadena.equals("too high")) {
                listaMay.add(numero);
            }
            if (cadena.equals("too low")) {
                listaMen.add(numero);
            }
            if (cadena.equals("right on")) {
                error = false;
                for (Integer listaMay1 : listaMay) {
                    if (numero >= listaMay1) {
                        error = true;
                        break;
                    }
                }
                for (Integer listaMen1 : listaMen) {
                    if (numero <= listaMen1) {
                        error = true;
                        break;
                    }
                }
                if (error) {
                    System.out.println("Stan is dishonest");
                } else {
                    System.out.println("Stan may be honest");
                }
                listaMay.clear();
                listaMen.clear();
            }
        }
    }

}
