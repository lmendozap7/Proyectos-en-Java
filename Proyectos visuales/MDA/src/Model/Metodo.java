/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

public class Metodo {

    private String modificador;
    private String tipoMethodo;
    private String tipoRetorno;
    private boolean conParametros;
    private String tipoParametro;

    public Metodo(String modificador, String tipoMethodo, String tipoRetorno, boolean conParametros, String tipoParametro) {
        this.modificador = modificador;
        this.tipoMethodo = tipoMethodo;
        this.tipoRetorno = tipoRetorno;
        this.conParametros = conParametros;
        this.tipoParametro = tipoParametro;
    }

    public boolean isConParametros() {
        return conParametros;
    }

    public void setConParametros(boolean conParametros) {
        this.conParametros = conParametros;
    }

    public String getModificador() {
        return modificador;
    }

    public void setModificador(String modificador) {
        this.modificador = modificador;
    }

    public String getTipoMethodo() {
        return tipoMethodo;
    }

    public void setTipoMethodo(String tipoMethodo) {
        this.tipoMethodo = tipoMethodo;
    }

    public String getTipoParametro() {
        return tipoParametro;
    }

    public void setTipoParametro(String tipoParametro) {
        this.tipoParametro = tipoParametro;
    }

    public String getTipoRetorno() {
        return tipoRetorno;
    }

    public void setTipoRetorno(String tipoRetorno) {
        this.tipoRetorno = tipoRetorno;
    }

   
}
