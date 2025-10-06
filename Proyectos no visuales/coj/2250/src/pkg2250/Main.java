package pkg2250;

import java.io.*;

public class Main{

    static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int T = Integer.parseInt(entrada.readLine());
        String texto, patron;
        for (int i = 1; i < T + 1; i++) {
            texto = entrada.readLine();
            patron = entrada.readLine();
            System.out.println("Case " + i + ": " + kmp(texto, patron));
        }
    }

//obtener frecuencia	
    public static int kmp(String texto, String patron) {
        int[] siguiente = prekmp(patron);
        int sol = 0;
        int i = 0, j = 0;
        int n = texto.length(), m = patron.length();

        while (i < n) {
            while (j >= 0 && texto.charAt(i) != patron.charAt(j)) {
                j = siguiente[j];
            }
            i++;
            j++;
            if (j == m) {
                sol++;
                j = siguiente[j];
            }
        }
        return sol;
    }

    public static int[] prekmp(String patron) {
        int[] siguiente = new int[patron.length() + 1];
        int i = 0, j = -1;
        siguiente[0] = -1;
        int n = patron.length();
        while (i < n) {
            while (j >= 0 && patron.charAt(i) != patron.charAt(j)) {
                j = siguiente[j];
            }
            i++;
            j++;
            siguiente[i] = j;
        }
        return siguiente;
    }
}
