package bolitas;

import Tablero.DemoPanel;
import javax.swing.JFrame;
/**
 *
 * @author edito
 */
public class Main {
        public Main() {
    }
    
    /**
     * @param args the command line arguments
     */
     public static void main( String args[] )
      {
        DemoPanel aplicacion = new DemoPanel();
        aplicacion.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE );
        aplicacion.setResizable(false);
        java.awt.Dimension screensize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
        aplicacion.setBounds((screensize.width - 600) / 2 ,(screensize.height - 600) / 2,600,600);
        
     }
    
}
