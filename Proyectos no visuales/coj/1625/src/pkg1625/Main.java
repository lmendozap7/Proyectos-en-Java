package pkg1625;

import java.util.Date;
import java.util.HashMap;
import java.util.Scanner;

/**
 *
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int casos = entrada.nextInt();
        int dia, mes, anno;
        HashMap<String, Integer> meses = new HashMap<>(12);
        String[] dias = {"SUNDAY", "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY"};
        meses.put("JANUARY", 1);
        meses.put("FEBRUARY", 2);
        meses.put("MARCH", 3);
        meses.put("APRIL", 4);
        meses.put("MAY", 5);
        meses.put("JUNE", 6);
        meses.put("JULY", 7);
        meses.put("AUGUST", 8);
        meses.put("SEPTEMBER", 9);
        meses.put("OCTOBER", 10);
        meses.put("NOVEMBER", 11);
        meses.put("DECEMBER", 12);
        for (int i = 0; i < casos; i++) {
            anno = entrada.nextInt();
            mes = meses.get(entrada.next()) - 1;
            dia = entrada.nextInt();
            Date hora = new Date(anno - 1900, mes, dia);
            System.out.println(dias[hora.getDay()]);
        }
    }

}
