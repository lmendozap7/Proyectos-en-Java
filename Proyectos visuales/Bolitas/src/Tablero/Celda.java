/*
 * Celda.java
 *
 * Created on February 2, 2008, 12:31 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tablero;

import java.awt.Point;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**
 *
 * @author edito
 */
public class Celda  extends  JLabel{
    //Atributos de la celda
    private Point position = new Point();
    private boolean active = false;
    private boolean hasBall = false;
    private Integer bola = null;
    private javax.swing.ImageIcon png;
    private javax.swing.ImageIcon gif;
    /** Creates a new instance of Celda */
    public Celda() {
    }

    public void setPosition(int x, int y) {
        this.position = new Point(x,y);
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Point getPosition() {
        return position;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isHasBall() {
        return hasBall;
    }

    public void setHasBall(boolean hasBall) {
        this.hasBall = hasBall;
    }

    public Integer getBola() {
        return bola;
    }

    public void setBola(Integer bola) {
        this.bola = bola;
        if(bola != null){
        switch (bola){
            case 1 : 
                png = new ImageIcon(getClass().getResource("/images/amar.PNG"));
                gif = new ImageIcon(getClass().getResource("/images/amar.gif"));break;
            case 2:
                png = new ImageIcon(getClass().getResource("/images/azul.PNG"));
                gif = new ImageIcon(getClass().getResource("/images/azul.gif"));break;
            case 3 :
                png = new ImageIcon(getClass().getResource("/images/cla.PNG"));
                gif = new ImageIcon(getClass().getResource("/images/cla.gif"));break;
            case 4 :
                png = new ImageIcon(getClass().getResource("/images/fof.PNG"));
                gif = new ImageIcon(getClass().getResource("/images/fof.gif"));break;
            case 5 :
                png = new ImageIcon(getClass().getResource("/images/rojo.PNG"));
                gif = new ImageIcon(getClass().getResource("/images/rojo.gif"));break;
            case 6 : 
                png = new ImageIcon(getClass().getResource("/images/ver.PNG"));
                gif = new ImageIcon(getClass().getResource("/images/ver.gif"));break;
            case 7 :
                png = new ImageIcon(getClass().getResource("/images/vio.PNG"));
                gif = new ImageIcon(getClass().getResource("/images/vio.gif"));break;
        }
    }
    }

    public ImageIcon getGif() {
        return gif;
    }

    public void setGif(ImageIcon gif) {
        this.gif = gif;
    }

    public ImageIcon getPng() {
        return png;
    }

    public void setPng(ImageIcon png) {
        this.png = png;
    }
    
    
}
