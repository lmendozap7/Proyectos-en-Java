package TDA;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;

public class jGrafoP<T> implements Serializable {

    protected jListaSE<T> Vertices = new jListaSE<T>();
    protected int Matriz[][];
    final int inf = 50000;

    public boolean EsVacio() {
        return Vertices.EsVacia();
    }

    public jGrafoP() {
    }

    public int[][] GMatriz() {
        return Matriz;
    }

    public jListaSE<T> GVertices() {
        return Vertices;
    }

    public int CantVerts() {
        return Vertices.Longitud();
    }

    public int CantArcos() {
        int cant = 0;
        int larg = CantVerts();
        for (int i = 0; i < larg; i++) {
            for (int j = 0; j < larg; j++) {
                if (Matriz[i][j] != inf) {
                    if (i == j) {
                        cant += 2;
                    } else {
                        cant++;
                    }
                }
            }
        }
        return cant / 2;
    }

    public boolean EstaVert(T v) throws jError {
        if (Vertices.Buscar(v) == -1) {
            return false;
        }
        return true;
    }

    public boolean EstaArco(T v1, T v2) throws jError {
        return Matriz[Vertices.Buscar(v1) - 1][Vertices.Buscar(v2) - 1] != inf;
    }

    public int PesoArco(T v1, T v2) throws jError {
        int peso = Matriz[Vertices.Buscar(v1) - 1][Vertices.Buscar(v2) - 1];
        return peso;
    }

    public void InsertarVert(T v) throws jError {
        if (EstaVert(v)) {
            throw new jError(" El punto ya existe ");
        } else {
            int larg = CantVerts();
            int nueva[][] = new int[larg + 1][larg + 1];

            for (int i = 0; i < larg; i++) {
                for (int j = 0; j < larg; j++) {
                    nueva[i][j] = Matriz[i][j];
                }
                nueva[i][larg] = inf;
            }
            for (int j = 0; j < larg + 1; j++) {
                nueva[larg][j] = inf;
            }
            Vertices.Adicionar(v);

            Matriz = nueva;
        }
    }

    public void InsertarArco(T v1, T v2, int peso) throws jError {
        if (peso < 1) {
            throw new jError(" La distancia entre puntos no debe ser menor que 1 m ");
        }
        int posv1, posv2;
        if (v1 == v2) {
            throw new jError(" El camino no es válido ");
        }

        posv1 = Vertices.Buscar(v1);

        posv2 = Vertices.Buscar(v2);

        posv1--;
        posv2--;
        if (Matriz[posv1][posv2] != inf) {
            throw new jError(" El camino ya existe ");
        }
        Matriz[posv1][posv2] = peso;
        Matriz[posv2][posv1] = peso;
    }

    public void CambiarArco(T v1, T v2, int peso) throws jError {
        if (peso < 1) {
            throw new jError(" La distancia entre puntos no debe ser menor que 1 m ");
        }
        int posv1, posv2;

        posv1 = Vertices.Buscar(v1);

        posv2 = Vertices.Buscar(v2);

        posv1--;
        posv2--;
        if (Matriz[posv1][posv2] == inf) {
            throw new jError(" el camino no existe ");
        }
        Matriz[posv1][posv2] = peso;
        Matriz[posv2][posv1] = peso;
    }

    public void EliminarVert(T v) throws jError {
        int pos;
        pos = Vertices.Buscar(v);
        int larg = CantVerts();
        int nueva[][] = new int[larg - 1][larg - 1];
        int k = 0;
        for (int i = 0; i < larg - 1; i++) {
            int l = 0;
            if (i == pos - 1) {
                k++;
            }
            for (int j = 0; j < larg - 1; j++) {
                if (j == pos - 1) {
                    l++;
                }
                nueva[i][j] = Matriz[k][l];
                l++;
            }
            k++;
        }
        Vertices.Eliminar(pos);
        Matriz = nueva;
    }

    public void EliminarArco(T v1, T v2) throws jError {
        int posv1, posv2;
        posv1 = Vertices.Buscar(v1);
        posv2 = Vertices.Buscar(v2);
        posv1--;
        posv2--;
        if (Matriz[posv1][posv2] == inf) {
            throw new jError(" El camino no existe ");
        }
        Matriz[posv1][posv2] = inf;
        Matriz[posv2][posv1] = inf;
    }

    public jListaSE<T> Adyacentes(T v) throws jError {
        jListaSE<T> list = new jListaSE<T>();
        int pos;
        pos = Vertices.Buscar(v);
        int larg = CantVerts();
        for (int i = 0; i < larg; i++) {
            if (Matriz[pos - 1][i] != inf) {
                list.Adicionar(Vertices.Obtener(i + 1));
            }
        }
        return list;
    }

    public void Reemplazar(T vv, T vn) throws jError {
        int pos = -1;
        pos = Vertices.Buscar(vv);
        if (Vertices.Buscar(vn) == -1) {
            Vertices.Eliminar(pos);
            Vertices.Insertar(vn, pos);
        } else {
            throw new jError(" El punto nuevo ya existe ");
        }
    }

    public int MenorCamino(T vinicio, T vfin, jListaSE<T> camino) throws Exception {
        int peso = 50000;
        try {
            int posini = 0;
            int posfin = 0;
            posini = Vertices.Buscar(vinicio);
            posfin = Vertices.Buscar(vfin);
            if (posfin > posini) {
                posfin--;
            } else if (posfin == posini) {
                throw new Exception(" El punto final no debe ser igual que el inicial");
            }
            int cant = Vertices.Longitud();
            int[] distancias = new int[cant];
            boolean[] rest = new boolean[cant];
            T[] predecesores = (T[]) new Object[cant];
            jListaSE<T> lista = new jListaSE<T>();
            T aux = null;
            for (int i = 1,  j = 1; i <= cant; i++) {
                if (i != posini) {
                    rest[j] = true;
                    predecesores[j] = vinicio;
                    lista.Adicionar(Vertices.Obtener(i));
                    distancias[j] = Matriz[posini - 1][i - 1];
                    j++;
                }
            }
            for (int i = 1; i < cant; i++) {
                int menor = inf;
                int pos = 0;
                for (int j = 1; j < cant; j++) {
                    if (distancias[j] < menor && rest[j]) {
                        menor = distancias[j];
                        pos = i;
                    }
                }
                if (pos > 0) {
                    aux = lista.Obtener(pos);
                    rest[pos] = false;
                    for (int k = 1; k < cant; k++) {
                        T temp = lista.Obtener(k);
                        int comp = PesoArco(aux, temp);
                        if (distancias[k] > distancias[pos] + comp) {
                            distancias[k] = distancias[pos] + comp;
                            predecesores[k] = aux;
                        }
                    }
                } else {
                    i = cant;
                }
            }
            peso = distancias[posfin];
            jPilaSE<T> vuelta = new jPilaSE<T>();
            vuelta.Push(vfin);

            while (vuelta.Top() != vinicio) {
                aux = predecesores[posfin];
                vuelta.Push(aux);
                if (aux != vinicio) {
                    posfin = lista.Buscar(aux);
                }
            }
            aux = vuelta.Pop();
            camino.Adicionar(aux);
            while (!vuelta.IsEmpty()) {
                try {
                    camino.Adicionar(vuelta.Pop());
                } catch (jError ex) {
                    Logger.getLogger(jGrafoP.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        } catch (jError ex) {
            Logger.getLogger(jGrafoP.class.getName()).log(Level.SEVERE, null, ex);
        }
        return peso;
    }

    public void SalvarFichero(File file) throws IOException {

        try {
            FileOutputStream os = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(os);
            oos.writeObject(Matriz);
        } catch (IOException ioException) {
            throw ioException;
        }
    }

    public void CargarFichero(File file) throws IOException, ClassNotFoundException {

        try {
            FileInputStream is = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(is);
            Matriz = (GMatriz());
        } catch (IOException ioException) {
            throw ioException;
        }
    }
}
