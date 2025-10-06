/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * AtributeVisual.java
 *
 * Created on 22-feb-2009, 7:27:52
 */
package Model;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import Model.KGenericListModel;
import com.sun.org.apache.bcel.internal.generic.BREAKPOINT;
import java.util.LinkedList;
import org.kswing.KListExtItem;


public class AtributeVisual extends javax.swing.JDialog {

    KGenericListModel model;
   LinkedList<String> valores;
    Variable b;
    boolean flag;
    EntityClass e=new EntityClass();

    /** Creates new form AtributeVisual */
    public AtributeVisual() {
        model = new KGenericListModel();
        valores = new LinkedList<String>();
        initComponents();
        flag = false;
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel2 = new javax.swing.JPanel();
        privateAt = new javax.swing.JRadioButton();
        publicAt = new javax.swing.JRadioButton();
        protectedAt = new javax.swing.JRadioButton();
        jPanel1 = new javax.swing.JPanel();
        staticcheck = new javax.swing.JCheckBox();
        finalcheck = new javax.swing.JCheckBox();
        volatilecheck = new javax.swing.JCheckBox();
        transiendcheck = new javax.swing.JCheckBox();
        aceptar = new javax.swing.JButton();
        cancel = new javax.swing.JButton();
        nameAtr = new javax.swing.JLabel();
        agregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList();
        jComboBox2 = new javax.swing.JComboBox();
        tipoDatAt = new javax.swing.JLabel();
        otroDatAtri = new javax.swing.JTextField();
        otroTipoDatAt = new javax.swing.JLabel();
        nombreAt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Agregar Atributos");
        setBounds(new java.awt.Rectangle(300, 200, 0, 0));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Modificadores de Acceso"));
        jPanel2.setOpaque(false);

        buttonGroup1.add(privateAt);
        privateAt.setText("private");
        privateAt.setOpaque(false);
        privateAt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                privateAtActionPerformed(evt);
            }
        });

        buttonGroup1.add(publicAt);
        publicAt.setText("public");
        publicAt.setOpaque(false);

        buttonGroup1.add(protectedAt);
        protectedAt.setText("protected");
        protectedAt.setOpaque(false);
        protectedAt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                protectedAtActionPerformed(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Otros Modificadores"));

        staticcheck.setText("static");
        staticcheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                staticcheckActionPerformed(evt);
            }
        });

        finalcheck.setText("final");
        finalcheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                finalcheckActionPerformed(evt);
            }
        });

        volatilecheck.setText("volatile");

        transiendcheck.setText("transient");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(staticcheck)
                .addGap(18, 18, 18)
                .addComponent(finalcheck)
                .addGap(18, 18, 18)
                .addComponent(volatilecheck)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(transiendcheck)
                .addContainerGap(44, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(staticcheck)
                    .addComponent(finalcheck)
                    .addComponent(volatilecheck)
                    .addComponent(transiendcheck))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(privateAt)
                        .addGap(39, 39, 39)
                        .addComponent(publicAt)
                        .addGap(32, 32, 32)
                        .addComponent(protectedAt)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(privateAt)
                    .addComponent(publicAt)
                    .addComponent(protectedAt))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        aceptar.setText("Aceptar");
        aceptar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aceptarActionPerformed(evt);
            }
        });

        cancel.setText("Cancelar");
        cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelActionPerformed(evt);
            }
        });

        nameAtr.setText("Nombre: ");

        agregar.setText("Agregar");
        agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarActionPerformed(evt);
            }
        });

        jList1.setModel(model);
        jScrollPane1.setViewportView(jList1);

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "seleccione", "int", "double", "float", "char", "String", "int[]", "double[]", "float[]", "char[]", "String[]" }));
        jComboBox2.setOpaque(false);
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });

        tipoDatAt.setText("Tipo de dato:");

        otroDatAtri.setOpaque(false);
        otroDatAtri.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                otroDatAtriActionPerformed(evt);
            }
        });

        otroTipoDatAt.setText("Otro");

        nombreAt.setOpaque(false);
        nombreAt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombreAtActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(nameAtr)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(nombreAt, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(tipoDatAt, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(otroTipoDatAt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(otroDatAtri, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(agregar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(10, 10, 10)
                                        .addComponent(aceptar)
                                        .addGap(26, 26, 26)
                                        .addComponent(cancel))
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nameAtr)
                    .addComponent(nombreAt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tipoDatAt)
                    .addComponent(otroTipoDatAt)
                    .addComponent(otroDatAtri, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(agregar)
                        .addGap(12, 12, 12)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(aceptar)
                    .addComponent(cancel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void staticcheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_staticcheckActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_staticcheckActionPerformed

    private void finalcheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_finalcheckActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_finalcheckActionPerformed

    private void privateAtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_privateAtActionPerformed
        // TODO add your handling code here:
}//GEN-LAST:event_privateAtActionPerformed

    private void protectedAtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_protectedAtActionPerformed
        // TODO add your handling code here:
}//GEN-LAST:event_protectedAtActionPerformed

    private void agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_agregarActionPerformed
        // TODO add your handling code here:

        if ((buttonGroup1.getSelection() != null && !buttonGroup1.getSelection().isSelected()) || nombreAt.getText().equals("") || (otroDatAtri.getText().equals("") && jComboBox2.getSelectedIndex() == 0)) {
            JOptionPane.showMessageDialog(this, "Revise los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } else if (privateAt.isSelected()) {
            //System.out.println("1");
            if (jComboBox2.getSelectedIndex() != 0) {
                b = new Variable("private", jComboBox2.getSelectedItem().toString(), nombreAt.getText());
            } else {
                b = new Variable("private", otroDatAtri.getText(), nombreAt.getText());
            }
            flag = true;
        } else if (publicAt.isSelected()) {
            // System.out.println("2");
            if (jComboBox2.getSelectedIndex() != 0) {
                b = new Variable("public", jComboBox2.getSelectedItem().toString(), nombreAt.getText());
            } else {
                b = new Variable("public", otroDatAtri.getText(), nombreAt.getText());
            }
            flag = true;
        } else if (protectedAt.isSelected()) {
            //  System.out.println("3");
            if (jComboBox2.getSelectedIndex() != 0) {
                b = new Variable("protected", jComboBox2.getSelectedItem().toString(), nombreAt.getText());
            } else {
                b = new Variable("protected", otroDatAtri.getText(), nombreAt.getText());
            }
            flag = true;
        }
        if (flag == true) {
            model.add(b);
            valores.add(b.toString());
            System.out.println(b.toString());
        }
        jComboBox2.setSelectedIndex(0);
        nombreAt.setText("");
        otroDatAtri.setText("");
        buttonGroup1.clearSelection();
}//GEN-LAST:event_agregarActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
        if (jComboBox2.getSelectedIndex() != 0) {
            otroDatAtri.setEnabled(false);
        } else {
            otroDatAtri.setText(null);
            otroDatAtri.setEnabled(true);
        }
}//GEN-LAST:event_jComboBox2ActionPerformed

    private void otroDatAtriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_otroDatAtriActionPerformed
        // TODO add your handling code here:
}//GEN-LAST:event_otroDatAtriActionPerformed

    private void nombreAtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreAtActionPerformed
        // TODO add your handling code here:
}//GEN-LAST:event_nombreAtActionPerformed

    private void aceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aceptarActionPerformed
        // TODO add your handling code here:
//     e.setAtr(valores);
       
        for (int i = 0; i < valores.size(); i++) {
         e.atr.add(valores.get(i).toString());
            System.out.println(e.atr.size());
        }
        dispose();
    }//GEN-LAST:event_aceptarActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_cancelActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {

            public void run() {
                AtributeVisual dialog = new AtributeVisual();
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {

                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton aceptar;
    private javax.swing.JButton agregar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton cancel;
    private javax.swing.JCheckBox finalcheck;
    private javax.swing.JComboBox jComboBox2;
    private javax.swing.JList jList1;
    public javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel nameAtr;
    private javax.swing.JTextField nombreAt;
    private javax.swing.JTextField otroDatAtri;
    private javax.swing.JLabel otroTipoDatAt;
    private javax.swing.JRadioButton privateAt;
    private javax.swing.JRadioButton protectedAt;
    private javax.swing.JRadioButton publicAt;
    private javax.swing.JCheckBox staticcheck;
    private javax.swing.JLabel tipoDatAt;
    private javax.swing.JCheckBox transiendcheck;
    private javax.swing.JCheckBox volatilecheck;
    // End of variables declaration//GEN-END:variables
}
