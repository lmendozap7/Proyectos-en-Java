/*
 * EleI.java
 *
 * Created on June 14, 2007, 12:56 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package pkgGameClass;

/**
 *
 * @author aosorio
 */
public class EleI extends Piece {

    /**
     * Creates a new instance of EleI
     */
    public EleI() {
        super();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                getMatriz()[i][j] = false;
            }
        }

        color = new java.awt.Color(255, 156, 88);

        getMatriz()[1][0] = true;
        getMatriz()[1][1] = true;
        getMatriz()[1][2] = true;
        getMatriz()[2][2] = true;
    }

}
