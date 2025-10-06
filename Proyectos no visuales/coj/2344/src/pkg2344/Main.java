package pkg2344;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/**
 *
 * @author alberto
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String pais;
        int oro, plata, bronce, size;
        List<Integer> gold = new ArrayList<>();
        List<Integer> silver = new ArrayList<>();
        List<Integer> bronc = new ArrayList<>();
        List<String> paises = new ArrayList<>();
        int temp = 0;
        int temp2 = 0;
        int temp3 = 0;
        String temp4;
        boolean bandera = true;
        while (bandera) {
            pais = in.next();
            if (pais.equals("#")) {
                break;
            } else {
                while (bandera) {
                    paises.add(pais);
                    oro = in.nextInt();
                    gold.add(oro);
                    plata = in.nextInt();
                    silver.add(plata);
                    bronce = in.nextInt();
                    bronc.add(bronce);
                    pais = in.next();
                    if (pais.equals("@") || pais.equals("#")) {
                        bandera = false;
                    }
                }
                size = gold.size();
                for (int i = 0; i < size; i++) {
                    for (int j = i; j < size; j++) {
                        if (gold.get(i) < gold.get(j)) {
                            temp = gold.get(i);
                            gold.set(i, gold.get(j));
                            gold.set(j, temp);
                            temp2 = silver.get(i);
                            silver.set(i, silver.get(j));
                            silver.set(j, temp2);
                            temp3 = bronc.get(i);
                            bronc.set(i, bronc.get(j));
                            bronc.set(j, temp3);
                            temp4 = paises.get(i);
                            paises.set(i, paises.get(j));
                            paises.set(j, temp4);
                        }
                    }
                }
                for (int i = 0; i < size; i++) {
                    for (int j = i; j < size; j++) {
                        if (i != j) {
                            if (Objects.equals(gold.get(i), gold.get(j))) {
                                if (silver.get(i) < silver.get(j)) {
                                    temp2 = silver.get(i);
                                    silver.set(i, silver.get(j));
                                    silver.set(j, temp2);
                                    temp3 = bronc.get(i);
                                    bronc.set(i, bronc.get(j));
                                    bronc.set(j, temp3);
                                    temp4 = paises.get(i);
                                    paises.set(i, paises.get(j));
                                    paises.set(j, temp4);
                                } else if (Objects.equals(silver.get(i), silver.get(j))) {
                                    if (bronc.get(i) < bronc.get(j)) {
                                        temp3 = bronc.get(i);
                                        bronc.set(i, bronc.get(j));
                                        bronc.set(j, temp3);
                                        temp4 = paises.get(i);
                                        paises.set(i, paises.get(j));
                                        paises.set(j, temp4);
                                    } else if (Objects.equals(bronc.get(i), bronc.get(j))) {
                                        if (0 < paises.get(i).compareToIgnoreCase(paises.get(j))) {
                                            temp4 = paises.get(i);
                                            paises.set(i, paises.get(j));
                                            paises.set(j, temp4);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                for (int i = 0; i < size; i++) {
                    System.out.println(paises.get(i));
                }
                if (!pais.equals("#")) {
                    System.out.println("@");
                }
                gold.clear();
                silver.clear();
                bronc.clear();
                paises.clear();
                if (!pais.equals("#")) {
                    bandera = true;
                }
            }
        }
    }
}
