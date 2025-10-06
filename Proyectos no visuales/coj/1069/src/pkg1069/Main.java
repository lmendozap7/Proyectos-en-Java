package pkg1069;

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
        int casos = entrada.nextInt(), bot, botC, cantIni;
        for (int i = 0; i < casos; i++) {
            bot = entrada.nextInt() + entrada.nextInt();
            botC = entrada.nextInt();
            if (botC == 0 || botC == 1) {
                System.out.println("0");
            } else {
                cantIni = 0;
                while (bot / botC >= 1) {
                    cantIni += bot / botC;
                    bot = bot / botC + bot % botC;
                }
                System.out.println(cantIni);
            }
        }
    }
}
