/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package semihashfile;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

public class Control {

    RandomAccessFile reg;
    RandomAccessFile control;
    String dir;
    ArrayList<Paciente> mostrar;

    public Control() throws FileNotFoundException {
        reg = new RandomAccessFile(new File("regHash.txt"), "rw");
        control = new RandomAccessFile(new File("registro.txt"), "rw");
        dir = "registro";
         mostrar= new ArrayList<Paciente>();
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public void agregar(Paciente p) throws IOException {
      //  this.setDir(dir);
        control.seek(control.length());
        control.writeBytes(p.toString());
        reg.seek((int)p.hashCode(p.getCI()));
        System.out.println(reg.getFilePointer());
        reg.writeBytes(p.toString());
    }

    public Paciente buscar(long p) throws IOException {
        Paciente e=null;
        reg.seek((int)e.hashCode(p));
        System.out.println((int)e.hashCode(p));
        String linea = reg.readLine();
        if (linea != null) {
            String[] val = linea.split("#");
            return new Paciente(val[0], val[1], Integer.parseInt(val[2]), val[3], val[4]);
        }
       return null;
    }

    public ArrayList<Paciente> leer() throws IOException {
        control.seek(0);
        String linea;
        String[] val;
        while ((linea = control.readLine()) != null) {
            val = linea.split("#");
            mostrar.add(new Paciente(val[0], val[1], Long.parseLong(val[2]), val[3], val[4]));
        }
        return mostrar;
    }

    public Object[][] cargarTabla() throws IOException {
        leer();
        Object[][] datos = new Object[mostrar.size()][5];
        for (int i = 0; i < mostrar.size(); i++) {
            datos[i][0] = mostrar.get(i).getNombre();
            datos[i][1] = mostrar.get(i).getApellidos();
            datos[i][2] = mostrar.get(i).getCI();
            datos[i][3] = mostrar.get(i).getTipoEnfermedad();
            datos[i][4] = mostrar.get(i).getHistClinica();
        }
        leer().clear();
        return datos;
    }

     public Object[][] cargarBuscado(Paciente e) throws IOException {
       
         Object[][] datos = new Object[1][5];
            datos[0][0] = e.getNombre();
            datos[0][1] = e.getApellidos();
            datos[0][2] = e.getCI();
            datos[0][3] = e.getTipoEnfermedad();
            datos[0][4] = e.getHistClinica();
        return datos;
    }
}
