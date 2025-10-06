/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package semihashfile;

/**
 *
 * @author Olver
 */
public class Paciente {

    private String nombre;
    private String apellidos;
    private long CI;
    private String tipoEnfermedad;
    private String histClinica;

    public Paciente(String nombre, String apellidos, long CI, String tipoEnfermedad, String histClinica) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.CI = CI;
        this.tipoEnfermedad = tipoEnfermedad;
        this.histClinica = histClinica;
    }

    public long getCI() {
        return CI;
    }

    public void setCI(int CI) {
        this.CI = CI;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getHistClinica() {
        return histClinica;
    }

    public void setHistClinica(String histClinica) {
        this.histClinica = histClinica;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoEnfermedad() {
        return tipoEnfermedad;
    }

    public void setTipoEnfermedad(String tipoEnfermedad) {
        this.tipoEnfermedad = tipoEnfermedad;
    }

    @Override
    public String toString(){
    return nombre+"#"+apellidos+"#"+CI+"#"+tipoEnfermedad+"#"+histClinica+"\n";
    }

    public int hashCode(long carnet) {
        String tem = String.valueOf(carnet).substring(6, 11);
        int res = Integer.parseInt(tem) / 13;
        return res;
    }
}
