/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg2418;

import java.util.Scanner;

/**
 *
 * @author luism
 */
public class Main {

    static StringBuilder cambiar(StringBuilder cadena, int inicio, int fin, char caracter) {
        for (int i = inicio; i < fin; i++) {
            cadena.setCharAt(i, caracter);
        }
        return cadena;
    }

    static StringBuilder revertir(StringBuilder cadena, int inicio, int fin) {
        StringBuilder palabra = new StringBuilder(cadena.substring(inicio, fin)).reverse();
        cadena.replace(inicio, fin, palabra.toString());
        return palabra;
    }

    static int contar(StringBuilder cadena, int inicio, int fin, char caracter) {
        int contador = 0;
        for (int i = inicio; i < fin; i++) {
            if (cadena.charAt(i) == caracter) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * @param args the command line arguments
     */
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        StringBuilder cadena = new StringBuilder(entrada.next());
        int operaciones = entrada.nextInt();
        String operacion;
        for (int i = 0; i < operaciones; i++) {
            operacion = entrada.next();
            switch (operacion) {
                case "S":
                    cambiar(cadena, entrada.nextInt() - 1, entrada.nextInt(), entrada.next().charAt(0));
                    break;
                case "R":
                    revertir(cadena, entrada.nextInt() - 1, entrada.nextInt());
                    break;
                default:
                    System.out.println(contar(cadena, entrada.nextInt() - 1, entrada.nextInt(), entrada.next().charAt(0)));
                    break;
            }
        }
    }

}
