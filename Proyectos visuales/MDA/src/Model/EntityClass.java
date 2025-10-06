
package Model;

import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.io.Serializable;
import java.util.LinkedList;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;


public class EntityClass extends JPanel implements Serializable{

    Point p;
    int cont = 1;
    public LinkedList<String> atr = new LinkedList<String>();
    public LinkedList<String> met = new LinkedList<String>();
    PanelCenter pan;


    public EntityClass() {
        initComponents();
    }

    public LinkedList<String> getAtr() {
        return atr;
    }

    public void setAtr(LinkedList<String> atr) {
        this.atr = atr;
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        panelAttribute = new javax.swing.JPanel();
        panelMethod = new javax.swing.JPanel();
        panelNombre = new javax.swing.JPanel();
        lblClassName = new javax.swing.JLabel();

        jPopupMenu1.setInvoker(this);

        jMenuItem1.setText("Add Attribute");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItem1);

        jMenuItem2.setText("Add Method");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItem2);

        setBorder(javax.swing.BorderFactory.createEtchedBorder());
        setAutoscrolls(true);
        setMinimumSize(new java.awt.Dimension(58, 90));
        setPreferredSize(new java.awt.Dimension(100, 80));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                formMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                formMouseExited(evt);
            }
        });
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                formMouseDragged(evt);
            }
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                formMouseMoved(evt);
            }
        });
        setLayout(new java.awt.BorderLayout());

        panelAttribute.setBackground(new java.awt.Color(255, 255, 255));
        panelAttribute.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        panelAttribute.setPreferredSize(new java.awt.Dimension(34, 40));
        panelAttribute.setLayout(new javax.swing.BoxLayout(panelAttribute, javax.swing.BoxLayout.Y_AXIS));
        add(panelAttribute, java.awt.BorderLayout.CENTER);

        panelMethod.setBackground(new java.awt.Color(255, 255, 255));
        panelMethod.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        panelMethod.setMinimumSize(new java.awt.Dimension(10, 100));
        panelMethod.setPreferredSize(new java.awt.Dimension(10, 25));
        panelMethod.setLayout(new javax.swing.BoxLayout(panelMethod, javax.swing.BoxLayout.Y_AXIS));
        add(panelMethod, java.awt.BorderLayout.SOUTH);

        panelNombre.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        panelNombre.setPreferredSize(new java.awt.Dimension(100, 25));
        panelNombre.setLayout(new java.awt.CardLayout());

        lblClassName.setBackground(new java.awt.Color(255, 255, 255));
        lblClassName.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Model/user16-1.png"))); // NOI18N
        lblClassName.setText("Class Name");
        lblClassName.setOpaque(true);
        lblClassName.setPreferredSize(new java.awt.Dimension(34, 25));
        panelNombre.add(lblClassName, "card2");

        add(panelNombre, java.awt.BorderLayout.PAGE_START);
    }// </editor-fold>//GEN-END:initComponents

    public void addAtribute(String a) {
        JLabel d = new JLabel(a);
//        p = panelAttribute.getLocationOnScreen();
        panelAttribute.add(d);
        atr.add(d.getText());
        if (atr.size() >= 2) {
            // this.setBounds(this.getX(), this.getY(), this.getWidth(), this.getHeight()+2);
            panelAttribute.setPreferredSize(new java.awt.Dimension(this.getWidth(), this.getHeight() + 15));
            this.setBounds(this.getX(), this.getY(), this.getWidth(), this.getHeight() + 16);
        }
        System.out.println("atr.length " +atr.size());
        d.revalidate();

    }

    private void formMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseDragged
        // TODO add your handling code here:
       PanelCenter c=new PanelCenter();
        if (SwingUtilities.isLeftMouseButton(evt)) {
           System.out.println("formMouseDragged");
            //Point temp = evt.getLocationOnScreen();
            Point temp = evt.getLocationOnScreen();
            this.setLocation(temp.x - 230, temp.y - 110);
            p = new Point(temp.x - 230, temp.y - 110);            
            this.repaint();
        }
    }//GEN-LAST:event_formMouseDragged

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        new AtributeVisual().setVisible(true);

//        JLabel d = new JLabel("Atributo");
//        p = panelAttribute.getLocationOnScreen();
//        panelAttribute.add(d);
//        atr.add(d.getText());
//        if(atr.size()>=2){
//       // this.setBounds(this.getX(), this.getY(), this.getWidth(), this.getHeight()+2);
//        panelAttribute.setPreferredSize(new java.awt.Dimension(this.getWidth(), this.getHeight() + 15 ));
//         this.setBounds(this.getX(), this.getY(), this.getWidth(), this.getHeight()+16);
//        }
//         d.revalidate();

//        cont++;
//        System.out.println(cont);
//        setBounds((int)p.getX(),(int)p.getY() ,25* cont,100 );


    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed

        JLabel d = new JLabel("Metodo");
        p = panelMethod.getLocationOnScreen();
        panelMethod.add(d);
        met.add(d.getText());
        if (met.size() >= 2) {
            this.setBounds(this.getX(), this.getY(), this.getWidth(), this.getHeight() + 2);
            panelMethod.setPreferredSize(new java.awt.Dimension(this.getWidth(), this.getHeight() - ((panelAttribute.getHeight()) + panelNombre.getHeight()) + 10));
            panelAttribute.setPreferredSize(new java.awt.Dimension(this.getWidth(), this.getHeight() - 17));
            panelAttribute.setPreferredSize(new java.awt.Dimension(this.getWidth(), this.getHeight() - 17));
            this.setBounds(this.getX(), this.getY(), this.getWidth(), this.getHeight() + 15);
        }
        d.revalidate();
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
        // TODO add your handling code here:

        if (SwingUtilities.isRightMouseButton(evt) && !jPopupMenu1.isVisible()) {
            jPopupMenu1.setLocation(evt.getXOnScreen(), evt.getYOnScreen());
            jPopupMenu1.setVisible(true);
        }
        for (int i = 0; i < atr.size(); i++) {
             addAtribute(atr.get(i));

        }
    }//GEN-LAST:event_formMouseClicked

    private void formMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseMoved
        // TODO add your handling code here:
        lblClassName.setForeground(Color.BLACK);
        lblClassName.setFont(new Font("Arial", Font.BOLD, 12));
    }//GEN-LAST:event_formMouseMoved

    private void formMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseExited
        // TODO add your handling code here:
        lblClassName.setForeground(Color.BLACK);
        lblClassName.setFont(new Font("Arial", Font.PLAIN, 12));
    }//GEN-LAST:event_formMouseExited

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JPopupMenu jPopupMenu1;
    public javax.swing.JLabel lblClassName;
    public javax.swing.JPanel panelAttribute;
    public javax.swing.JPanel panelMethod;
    private javax.swing.JPanel panelNombre;
    // End of variables declaration//GEN-END:variables
}
