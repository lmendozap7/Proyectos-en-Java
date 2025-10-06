/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1753;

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
        for (int i = 0; i < casos; i++) {
            String cadena = entrada.next();
            StringBuilder concatenar = new StringBuilder(cadena.length());
            for (int j = 0; j < cadena.length(); j++) {
                switch (cadena.charAt(j)) {
                    case 'a':
                    case 'A':
                    case 'b':
                    case 'B':
                    case 'c':
                    case 'C':
                        concatenar.append("2");
                        break;
                    case 'd':
                    case 'D':
                    case 'e':
                    case 'E':
                    case 'f':
                    case 'F':
                        concatenar.append("3");
                        break;
                    case 'g':
                    case 'G':
                    case 'h':
                    case 'H':
                    case 'i':
                    case 'I':
                        concatenar.append("4");
                        break;
                    case 'j':
                    case 'J':
                    case 'k':
                    case 'K':
                    case 'l':
                    case 'L':
                        concatenar.append("5");
                        break;
                    case 'm':
                    case 'M':
                    case 'n':
                    case 'N':
                    case 'o':
                    case 'O':
                        concatenar.append("6");
                        break;
                    case 'p':
                    case 'P':
                    case 'q':
                    case 'Q':
                    case 'r':
                    case 'R':
                    case 's':
                    case 'S':
                        concatenar.append("7");
                        break;
                    case 't':
                    case 'T':
                    case 'u':
                    case 'U':
                    case 'v':
                    case 'V':
                        concatenar.append("8");
                        break;
                    case 'w':
                    case 'W':
                    case 'x':
                    case 'X':
                    case 'y':
                    case 'Y':
                    case 'z':
                    case 'Z':
                        concatenar.append("9");
                        break;
                }

            }
            if (concatenar.toString().equals(concatenar.reverse().toString())) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }

}
