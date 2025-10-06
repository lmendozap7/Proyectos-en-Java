/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package carnet;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

public class CarnetGUI extends javax.swing.JDialog {

    JScrollPane panel1;
    JTable tabla1;

    public CarnetGUI(Object[][] datos) {
        // TODO Auto-generated constructor stub
        this.setTitle("Tabla de Datos");
        Object[] titulos = {"Nombre", "Direccion", "CI", "Peso", "Color"};

        tabla1 = new JTable();
        TableModel modelo = new DefaultTableModel(datos, titulos);
        tabla1.setModel(modelo);

        panel1 = new JScrollPane(tabla1);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setBounds(0, 0, 500, 250);
        setLayout(new BorderLayout());
        add(panel1, "Center");
        setVisible(true);
    }
}
