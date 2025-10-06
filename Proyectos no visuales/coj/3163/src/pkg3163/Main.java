/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg3163;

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
        String home = entrada.next();
        String away = entrada.next();
        String tipoEquipo, tipoTarjeta;
        List<Integer> equipoHome = new ArrayList<>();
        List<Integer> equipoAway = new ArrayList<>();
        int casos = entrada.nextInt(), minuto, numero;
        for (int i = 0; i < casos; i++) {
            minuto = entrada.nextInt();
            tipoEquipo = entrada.next();
            numero = entrada.nextInt();
            tipoTarjeta = entrada.next();
            switch (tipoEquipo) {
                case "h":
                    switch (tipoTarjeta) {
                        case "y":
                            if (equipoHome.contains(numero)) {
                                equipoHome.remove(Integer.valueOf(numero));
                                System.out.println(home + " " + numero + " " + minuto);
                            } else {
                                equipoHome.add(numero);
                            }
                            break;
                        case "r":
                            equipoHome.remove(Integer.valueOf(numero));
                            System.out.println(home + " " + numero + " " + minuto);
                            break;
                    }
                    break;
                case "a":
                    switch (tipoTarjeta) {
                        case "y":
                            if (equipoAway.contains(numero)) {
                                equipoAway.remove(Integer.valueOf(numero));
                                System.out.println(away + " " + numero + " " + minuto);
                            } else {
                                equipoAway.add(numero);
                            }
                            break;
                        case "r":
                            equipoAway.remove(Integer.valueOf(numero));
                            System.out.println(away + " " + numero + " " + minuto);
                            break;
                    }
                    break;
            }
        }

    }

}
