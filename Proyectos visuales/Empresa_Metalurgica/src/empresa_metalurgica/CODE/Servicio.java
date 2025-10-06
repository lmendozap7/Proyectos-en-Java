/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package empresa_metalurgica.CODE;

/**
 *
 * @author rene
 */
public class Servicio {
    String nombre_cliente;
    String nombre_trabajador;
    String id;
    String ci_cliente;
    String ci_trabajador;

    public Servicio(String nombre_cliente, String nombre_trabajador) {
        this.nombre_cliente = nombre_cliente;
        this.nombre_trabajador = nombre_trabajador;
    }

    public Servicio(String id, String ci_cliente, String ci_trabajador) {
        this.id = id;
        this.ci_cliente = ci_cliente;
        this.ci_trabajador = ci_trabajador;
    }

    public String getNombre_cliente() {
        return nombre_cliente;
    }

    public void setNombre_cliente(String nombre_cliente) {
        this.nombre_cliente = nombre_cliente;
    }

    public String getNombre_trabajador() {
        return nombre_trabajador;
    }

    public void setNombre_trabajador(String nombre_trabajador) {
        this.nombre_trabajador = nombre_trabajador;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCi_cliente() {
        return nombre_cliente;
    }

    public void setCi_cliente(String ci_cliente) {
        this.nombre_cliente = ci_cliente;
    }

    public String getCi_trabajador() {
        return nombre_trabajador;
    }

    public void setCi_trabajador(String ci_trabajador) {
        this.nombre_trabajador = ci_trabajador;
    }
    
    
    
}
