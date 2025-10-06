/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package carnet;

import java.util.*;

public class CarnetConjunto {

    private ArrayList<Carnet> lista;

    CarnetConjunto() {
        lista = new ArrayList<Carnet>();
    }

    public void agregar(Carnet c) {
        lista.add(c);
    }

    public Object[][] getDatos() {
        Object[][] datos = new Object[5][lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            datos[i][0] = lista.get(i).getNombre();
            datos[i][1] = lista.get(i).getDirecc();
            datos[i][2] = lista.get(i).getCI();
            datos[i][3] = lista.get(i).getPeso();
            datos[i][4] = lista.get(i).getColor();
        }
        return datos;
    }
}
