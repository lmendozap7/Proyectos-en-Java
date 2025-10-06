/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1835;

import java.util.ArrayList;
import java.util.Collections;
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
        int cantidad = entrada.nextInt();
        int frecuencia = entrada.nextInt();
        int preguntas = entrada.nextInt();
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            lista.add(entrada.nextInt());
        }
        for (int i = 0; i < preguntas; i++) {
            int inicio = entrada.nextInt() - 1;
            int fin = entrada.nextInt();
            boolean bandera = false;
            for (int j = 0; j < lista.subList(inicio, fin).size(); j++) {
                if (Collections.frequency(lista.subList(inicio, fin), lista.subList(inicio, fin).get(j)) >= frecuencia) {
                    System.out.println("YES " + lista.subList(inicio, fin).get(j));
                    bandera = true;
                    break;
                }
            }
            if (!bandera) {
                System.out.println("NO");
            }
        }
    }

}
