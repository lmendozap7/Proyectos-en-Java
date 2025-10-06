package pkg1086;

import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

    static final int MAXP = 4600000;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int numero;
        try (PrintWriter out = new PrintWriter(System.out)) {
            int mio[] = criba(MAXP);
            for (int i = 0; i < 10; i++) {
                numero = in.nextInt();
                out.println(mio[numero]);
            }
        }
    }

    public static int[] criba(int num) {
        boolean[] primos = new boolean[num];
        int[] cant = new int[num];
        int cont = 1;
        for (int i = 2; i < num; i++) {
            if (!primos[i]) {
                cant[i] = cont++;
                for (int j = i + i; j < num; j += i) {
                    primos[j] = true;
                }
            } else {
                cant[i] = cont - 1;
            }
        }
        return cant;
    }
}
