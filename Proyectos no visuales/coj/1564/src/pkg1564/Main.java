/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1564;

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
        int cantidad;
        String nombre, sexo, hombre = "", mujer = "";
        double pesoInicial, pesoFinal, porCientoMasc = 0, porCientoFem = 0, calculo;
        while (true) {
            cantidad = entrada.nextInt();
            if (cantidad == 0) {
                break;
            }
            for (int i = 0; i < cantidad; i++) {
                nombre = entrada.next();
                sexo = entrada.next();
                pesoInicial = entrada.nextDouble();
                pesoFinal = entrada.nextDouble();
                calculo = (pesoInicial - pesoFinal) / pesoInicial * 100;
                if (pesoInicial > pesoFinal) {
                    if (sexo.equals("M")) {
                        if (porCientoMasc < calculo) {
                            porCientoMasc = calculo;
                            hombre = nombre;
                        }
                    } else {
                        if (porCientoFem < calculo) {
                            porCientoFem = calculo;
                            mujer = nombre;
                        }
                    }
                }
            }
            System.out.printf("%s %.2f", hombre, porCientoMasc);
            System.out.print("%");
            System.out.printf(" %s %.2f", mujer, porCientoFem);
            System.out.println("%");
        }
    }

}
