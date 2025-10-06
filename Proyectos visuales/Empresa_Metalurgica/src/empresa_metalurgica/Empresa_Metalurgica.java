/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package empresa_metalurgica;

import empresa_metalurgica.GUI.ConectarGUI;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import org.jvnet.substance.skin.SubstanceBusinessBlackSteelLookAndFeel;

/**
 *
 * @author rene
 */
public class Empresa_Metalurgica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            // TODO code application logic here

            UIManager.setLookAndFeel(new SubstanceBusinessBlackSteelLookAndFeel());
            new ConectarGUI().setVisible(true);          
        } catch (UnsupportedLookAndFeelException ex) {
            Logger.getLogger(Empresa_Metalurgica.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
