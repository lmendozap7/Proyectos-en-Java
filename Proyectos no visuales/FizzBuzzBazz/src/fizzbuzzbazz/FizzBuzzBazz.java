/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fizzbuzzbazz;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author luism
 */
public class FizzBuzzBazz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<String> lista = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 4 == 0 && i % 5 == 0) {
                lista.add("FizzBuzzBazz");
            } else if (i % 3 == 0 && i % 4 == 0) {
                lista.add("FizzBuzz");
            } else if (i % 3 == 0) {
                lista.add("Fizz");
            } else if (i % 4 == 0) {
                lista.add("Buzz");
            } else if (i % 5 == 0) {
                lista.add("Bazz");
            } else {
                lista.add(String.valueOf(i));
            }
        }
        System.out.println(lista);
    }

}
