/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package carnet;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Controladora extends javax.swing.JFrame {

    private static JPanel p;
    private static JLabel l, l2, l3, l4, l5;
    private static JTextField t, t2, t3, t4, t5 = null;
    private static JButton b, b2 = null;
    private final JMenuBar menuBar;
    private final JMenu menuFile;
    private final JMenuItem saveMenuItem;
    private final JMenuItem loadMenuItem;
    static MyFichero c;

    public Controladora() {
        c = new MyFichero();
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("ADICIONAR CARNET");
        this.setBounds(300, 150, 320, 190);
        this.setResizable(false);

        menuBar = new JMenuBar();
        menuBar.setBounds(0, 0, 320, 20);
        menuFile = new JMenu("Archivo");

        saveMenuItem = new JMenuItem("Salvar");
        saveMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                int cont = 0;
                try {

                    c.saveCarnet();
                    cont++;
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "El fichero: " + MyFichero.nomFichero + "\n no se ha creado", "Error", JOptionPane.ERROR_MESSAGE);
                    cont--;
                }
                if (cont == 1) {
                    JOptionPane.showMessageDialog(null, "El fichero: " + MyFichero.nomFichero + "\n ha sido creado con exito", "Informacion", JOptionPane.INFORMATION_MESSAGE);
                }

            }
        });
        loadMenuItem = new JMenuItem("Cargar");
        loadMenuItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                int cont = 0;
                try {
                    c.setCar(MyFichero.LoadCarnet());
                    cont++;
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "El fichero: " + MyFichero.nomFichero + "\n no fue encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                    cont--;
                }
                if (cont == 1) {
                    JOptionPane.showMessageDialog(null, "El fichero: " + MyFichero.nomFichero + "\n ha sido crgado con exito", "Informacion", JOptionPane.INFORMATION_MESSAGE);
                }

            }
        });
        menuFile.add(saveMenuItem);
        menuFile.add(loadMenuItem);

        menuBar.add(menuFile);

        this.add(menuBar);

        p = new JPanel();
        p.setLayout(null);

        l = new JLabel("Nombre: ");
        l.setBounds(20, 25, 90, 25);
        l.setVisible(true);

        t = new JTextField();
        t.setBounds(100, 24, 130, 20);
        t.setVisible(true);

        l2 = new JLabel("Direccion: ");
        l2.setBounds(20, 50, 90, 25);
        l2.setVisible(true);

        t2 = new JTextField();
        t2.setBounds(100, 48, 200, 20);
        t2.setVisible(true);

        l3 = new JLabel("CI: ");
        l3.setBounds(20, 75, 90, 25);
        l3.setVisible(true);

        t3 = new JTextField();
        t3.setBounds(100, 76, 90, 20);
        t3.setVisible(true);

        l4 = new JLabel("Peso:");
        l4.setBounds(20, 102, 90, 25);
        l4.setVisible(true);

        t4 = new JTextField();
        t4.setBounds(100, 106, 60, 20);
        t4.setVisible(true);

        l5 = new JLabel("Color:");
        l5.setBounds(200, 103, 60, 25);
        l5.setVisible(true);

        t5 = new JTextField();
        t5.setBounds(250, 106, 50, 20);
        t5.setVisible(true);

        b = new JButton("Aceptar");
        b.setBounds(60, 140, 90, 20);
        b.setVisible(true);

        b.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                long n = 0;
                String n1 = t3.getText();
                int cont = 0;
                if (n1.length() == 11) {
                    try {
                        n = Long.parseLong(n1);
                        cont++;
                    } catch (NumberFormatException e) {
                        cont--;
                        JOptionPane.showMessageDialog(null, "El CI no puede contener letras", "Error", JOptionPane.ERROR_MESSAGE);
                        t3.setText("");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "El CI debe tener 11 caracteres", "Error", JOptionPane.ERROR_MESSAGE);
                    t3.setText("");
                }

                float peso = 0;
                String p = t4.getText();
                try {
                    peso = Float.parseFloat(p);
                    cont++;
                } catch (NumberFormatException e) {
                    cont--;
                    JOptionPane.showMessageDialog(null, "El peso no puede contener letras", "Error", JOptionPane.ERROR_MESSAGE);
                    t4.setText("");
                }
                if (cont == 2) {
                    Carnet cc = new Carnet(String.valueOf(n), t.getText(), String.valueOf(peso), t5.getText(), t2.getText());
                    c.addCarnet(cc);

                    t.setText("");
                    t2.setText("");
                    t3.setText("");
                    t4.setText("");
                    t5.setText("");
                }

            }
        });

        b2 = new JButton("Mostrar");
        b2.setBounds(165, 140, 90, 20);
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                new CarnetGUI(c.getDatos());

            }
        });
        b2.setVisible(true);

        p.add(l);
        p.add(t);
        p.add(l2);
        p.add(t2);
        p.add(l3);
        p.add(t3);
        p.add(l4);
        p.add(t4);
        p.add(l5);
        p.add(t5);
        p.add(b);
        p.add(b2);
        this.add(p);
        this.setVisible(true);

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Controladora();

            }
        });
    }
}
