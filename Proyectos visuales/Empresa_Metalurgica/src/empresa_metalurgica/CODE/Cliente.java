/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package empresa_metalurgica.CODE;

/**
 *
 * @author rene
 */
public class Cliente {
    String nombre;
    String ci;
    String direccion;

    public Cliente(String nombre, String ci, String direccion) {
        this.nombre = nombre;
        this.ci = ci;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    
}
