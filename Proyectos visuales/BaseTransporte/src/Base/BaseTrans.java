
package Base;

import java.io.Serializable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import TDA.jGrafoP;
import TDA.*;
import java.io.File;
import java.io.IOException;


public class BaseTrans implements Serializable {

    jGrafoP<Almacen> Almacenes;

    public BaseTrans() {
        Almacenes = new jGrafoP<Almacen>();
    }

    public void AgregarAlmacen(Almacen aux) throws Exception {
        Almacenes.InsertarVert(aux);
    }

    public void CrearCaminoEntre(Almacen v1, Almacen v2, int peso) throws Exception {
        Almacenes.InsertarArco(v1, v2, peso);
    }

    public void EliminarCaminoEntre(Almacen v1, Almacen v2) throws Exception {
        Almacenes.EliminarArco(v1, v2);
    }

    public void EliminarAlmacen(Almacen aux) throws Exception {
        Almacenes.EliminarVert(aux);
    }

    public int Longitud() {
        return Almacenes.CantVerts();
    }

    public void SalvarFichero(File file) throws IOException {

        try {

            FileOutputStream os = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(os);
            oos.writeObject(Almacenes);
        } catch (IOException ioException) {
            throw ioException;
        }
    }

    public void CargarFichero(File file) throws IOException, ClassNotFoundException {

        try {
            FileInputStream is = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(is);
            Almacenes = (jGrafoP<Almacen>) ois.readObject();
        } catch (IOException ioException) {
            throw ioException;
        }
    }
}
