
import java.util.Scanner;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author kunkun220189
 */
public class Main {

    /**
     * @param x
     * @return
     */
    public static int[] bin(int x) {
        int[] res = {1, 1};
        if (x == 0) {
            return res;
        }
        int[] aux = new int[(int) (Math.log(x) / Math.log(2)) + 2];
        int c = 0;
        int m = x;
        int z = 0;
        while (m > 0) {
            aux[c] = m % 2;
            if (m % 2 == 1) {
                z++;
            }
            m /= 2;
            c++;
        }
        aux[c] = z;
        return aux;
    }

    public static String procesar(int x) {
        String res = "";
        if (x == 0) {
            return "0";
        }
        int[] list = bin(x);
        for (int i = list.length - 2; i >= 0; i--) {
            if (list[i] != 0) {
                if (i == 1) {
                    res += "2+";
                } else {
                    res += "2" + "(" + procesar(i) + ")+";
                }
            }
        }

        return res.substring(0, res.length() - 1);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt(), numero;
        for (int i = 0; i < casos; i++) {
            numero = entrada.nextInt();
            System.out.println(numero + "=" + procesar(numero));
        }
    }
}
