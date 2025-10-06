/*
 * Barra.java
 *
 * Created on June 14, 2007, 12:50 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package pkgGameClass;

/**
 *
 * @author aosorio
 */
public class Barra extends Piece {

    /**
     * Creates a new instance of Barra
     */
    public Barra() {
        super();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                getMatriz()[i][j] = false;
            }
        }

        color = new java.awt.Color(255, 255, 0);

        getMatriz()[2][0] = true;
        getMatriz()[2][1] = true;
        getMatriz()[2][2] = true;
        getMatriz()[2][3] = true;
    }

}
