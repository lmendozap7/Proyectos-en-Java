/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package empresa_metalurgica.CODE;

/**
 *
 * @author rene
 */
public class Trabajador {
    String ci;
    String nombre;
    double salario;
    String email;

    public Trabajador(String ci, String nombre, double salario, String email) {
        this.ci = ci;
        this.nombre = nombre;
        this.salario = salario;
        this.email = email;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
    
}
