/*
 * Square.java
 *
 * Created on June 13, 2007, 11:39 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package pkgGameClass;

/**
 *
 * @author aosorio
 */
public class Square extends Piece {

    public Square() {
        super();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                getMatriz()[i][j] = false;
            }
        }

        color = new java.awt.Color(153, 240, 74);

        getMatriz()[1][1] = true;
        getMatriz()[2][2] = true;
        getMatriz()[1][2] = true;
        getMatriz()[2][1] = true;
    }

}
