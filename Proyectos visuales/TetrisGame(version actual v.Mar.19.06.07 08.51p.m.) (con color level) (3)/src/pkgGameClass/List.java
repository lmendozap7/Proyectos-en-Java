package pkgGameClass;

import java.io.Serializable;

public class List<T> implements Serializable {

    private T[] elementos;
    private int cantReal;
    private int capacidad;

    public List() {
        super();
        capacidad = 100;
        elementos = (T[]) new Object[capacidad];
        cantReal = 0;
    }

    private void MoreMemory() {

        T[] temporal = (T[]) new Object[cantReal];
        System.arraycopy(elementos, 0, temporal, 0, cantReal);

        capacidad += 100;
        elementos = (T[]) new Object[capacidad];
        System.arraycopy(temporal, 0, elementos, 0, cantReal);
    }

    public int getCount() {
        return cantReal;
    }

    public T[] toArray() {
        return elementos;
    }

    public boolean Remove(int pos) {

        if (pos < 0 && pos >= cantReal) {
            return false;
        }

        for (int i = pos; i < cantReal - 1; i++) {
            elementos[i] = elementos[i + 1];
        }

        cantReal--;
        return true;
    }

    public void AddItem(T elemento) {

        if (cantReal == elementos.length) {
            MoreMemory();
        }

        elementos[cantReal++] = elemento;

    }

    public void AddRange(T[] elementos) {
        for (T elemento : elementos) {
            AddItem(elemento);
        }
    }

    public void InsertItem(int pos, T elemento) throws Exception {

        if (pos < 0 && pos > cantReal) {
            throw new Exception("Posicion fuera de Rango.");
        }

        if (pos == cantReal) {
            AddItem(elemento);
        } else {

            if (cantReal == capacidad) {
                MoreMemory();
            }

            for (int i = cantReal; i > pos; i--) {
                elementos[i] = elementos[i - 1];
            }

            elementos[pos] = elemento;
            cantReal++;
        }

    }

    public T getItem(int pos) {

        if (pos < 0 && pos >= cantReal) {
            return null;
        }

        return elementos[pos];
    }

    //intercambiar elementos de posicion, retorna true si se intercambiaron
    public boolean SwapItems(int firt_pos, int second_pos) {
        if (firt_pos >= second_pos || firt_pos < 0 || second_pos >= cantReal) {
            return false; //lanzar excepcion
        }
        T temp = elementos[firt_pos];
        elementos[firt_pos] = elementos[second_pos];
        elementos[second_pos] = temp;
        return true;
    }

    public boolean IsEmpty() {
        return cantReal == 0;
    }
}
