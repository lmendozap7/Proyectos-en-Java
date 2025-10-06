/*
 * ZetaI.java
 *
 * Created on June 14, 2007, 12:55 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package pkgGameClass;

/**
 *
 * @author aosorio
 */
public class ZetaI extends Piece {

    /**
     * Creates a new instance of ZetaI
     */
    public ZetaI() {
        super();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                getMatriz()[i][j] = false;
            }
        }

        color = new java.awt.Color(139, 205, 255);

        getMatriz()[2][0] = true;
        getMatriz()[2][1] = true;
        getMatriz()[1][1] = true;
        getMatriz()[1][2] = true;
    }

}
