/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * Panel.java
 *
 * Created on 17-feb-2011, 8:08:31
 */

package Model;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JPanel;

public class Panel extends JPanel{
public LinkedList<VisualClass> lista=new LinkedList<VisualClass>();
public boolean flag=true;
public boolean reset=true;

    public Panel() {
  //   lista.add(new clasPanel());
    
    }

    public void add(VisualClass c){
        lista.add(c);
    }

    @Override
public void paint(Graphics f){

Graphics2D g=(Graphics2D)f;
g.setColor(Color.white);
//g.fillRect(0,0,900,700);

if(reset==false){
reset(g);
}
//for(int i=0;i<lista.size();++i){
//if(flag==false){
//paintRect1(g);
//}
//flag=true;
//lista.get(i).dibujar(g);
//}

}


//public void paintRect1(Graphics2D g){
//g.setColor(Color.black);
//for(int j=0;j<lista.size()-1;++j){
//g.drawLine(lista.get(j).bordes[0],lista.get(j).bordes[1],lista.get(j+1).bordes[0],lista.get(j+1).bordes[1]);
//}
//}

public void reset(Graphics2D g){
lista.clear();
reset=true;
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

  

}
