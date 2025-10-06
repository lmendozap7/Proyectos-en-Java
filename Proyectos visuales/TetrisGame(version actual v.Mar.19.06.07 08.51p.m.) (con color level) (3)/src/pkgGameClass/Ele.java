/*
 * Ele.java
 *
 * Created on June 14, 2007, 12:52 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package pkgGameClass;

/**
 *
 * @author aosorio
 */
public class Ele extends Piece {

    /**
     * Creates a new instance of Ele
     */
    public Ele() {
        super();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                getMatriz()[i][j] = false;
            }
        }

        color = new java.awt.Color(255, 56, 140);

        getMatriz()[2][0] = true;
        getMatriz()[2][1] = true;
        getMatriz()[2][2] = true;
        getMatriz()[1][2] = true;
    }

}
