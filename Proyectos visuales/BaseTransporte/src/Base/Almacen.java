
package Base;

import java.io.Serializable;


public class Almacen implements Serializable {

    String Nombre;

    public Almacen(String Nombre) {
        this.Nombre = Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getNombre() {
        return Nombre;
    }
}
