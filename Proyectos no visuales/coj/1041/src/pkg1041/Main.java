/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1041;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<String> lista = new ArrayList<>();
        NumberFormat formato = NumberFormat.getInstance();
        formato.setMinimumFractionDigits(2);
        formato.setMaximumFractionDigits(2);
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                float numero = Float.parseFloat(i + "6.789" + j);
                if (!lista.contains(formato.format(numero / 72).replace(",", "."))) {
                    lista.add(formato.format(numero / 72).replace(",", "."));
                }

            }
        }
        for (Object lista1 : lista) {
            System.out.println(lista1);
        }

    }

}
