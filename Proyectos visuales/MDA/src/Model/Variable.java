/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

public class Variable {
//private int cantAtrib;

    private String modAcces;
    private String otroModif;
    private String atributo;
    private String tipo;

    public Variable(String modAcces, String tipo, String atributo) {
        super();
        this.modAcces = modAcces;
        this.tipo = tipo;
        this.atributo = atributo;
        this.otroModif=null;

    }

    public Variable(String modAcces, String otroModif, String atributo, String tipo) {
        this.modAcces = modAcces;
        this.otroModif = otroModif;
        this.atributo = atributo;
        this.tipo = tipo;
    }


    public String getModAcces() {
        return modAcces;
    }

    public void setModAcces(String modAcces) {
        this.modAcces = modAcces;
    }

    public String getAtributo() {
        return atributo;
    }

    public void setAtributo(String atributo) {
        this.atributo = atributo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
    if(otroModif==null)
        return "  " + modAcces + " " + tipo + " " + atributo + ";";
    return "  " + modAcces + " " + otroModif + " "+ tipo + " " + atributo + ";";
    }
}
