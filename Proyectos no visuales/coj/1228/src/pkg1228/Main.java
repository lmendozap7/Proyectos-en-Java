/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg1228;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author luism
 */
public class Main {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        List<String> lista = new ArrayList<>();
        Set<String> conjunto = new TreeSet<>();
        while (entrada.ready()) {
            lista.add(entrada.readLine());
        }
        for (String cadena : lista) {
            for (String cadena2 : lista) {
                for (String cadena3 : lista) {
                    if (!cadena.equals(cadena2) && !cadena2.equals(cadena3)) {
                        if (cadena.equals(cadena2.concat(cadena3)) || cadena.equals(cadena3.concat(cadena2))) {
                            conjunto.add(cadena);
                        }
                    }
                }
            }
        }
        for (Iterator<String> iterator = conjunto.iterator(); iterator.hasNext();) {
            System.out.println(iterator.next());
        }
    }

}
