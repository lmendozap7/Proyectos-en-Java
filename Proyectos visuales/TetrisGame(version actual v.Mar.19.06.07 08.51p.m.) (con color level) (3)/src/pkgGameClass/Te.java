/*
 * Te.java
 *
 * Created on June 14, 2007, 12:41 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package pkgGameClass;

/**
 *
 * @author aosorio
 */
public class Te extends Piece {

    /**
     * Creates a new instance of Te
     */
    public Te() {
        super();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                getMatriz()[i][j] = false;
            }
        }

        color = new java.awt.Color(255, 91, 91);

        getMatriz()[0][1] = true;
        getMatriz()[1][1] = true;
        getMatriz()[2][1] = true;
        getMatriz()[1][2] = true;
    }

}
