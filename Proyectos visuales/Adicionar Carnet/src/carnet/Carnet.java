/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package carnet;

public class Carnet {

    private String CI;
    private String nombre;
    private String peso;
    private String color;
    private String direcc;

    public Carnet(String CI, String nombre, String peso, String color, String direcc) {
        this.CI = CI;
        this.nombre = nombre;
        this.peso = peso;
        this.color = color;
        this.direcc = direcc;

    }

    public String getCI() {
        return CI;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPeso() {
        return peso;
    }

    public String getColor() {
        return color;
    }

    public String getDirecc() {
        return direcc;
    }
}
