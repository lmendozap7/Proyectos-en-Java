/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package empresa_metalurgica.CODE;

import empresa_metalurgica.GUI.ControlGUI;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JProgressBar;

/**
 *
 * @author rene
 */
public class Timer extends Thread {

    JProgressBar progressBar;
    JFrame parent;

    public Timer(JProgressBar progressBar, JFrame parent) {
        this.progressBar = progressBar;
        this.parent = parent;
    }

    public void run() {
        for (int i = 0; i < 100; i++) {
            progressBar.setValue(i);
            try {
                sleep(30);
            } catch (InterruptedException ex) {
                Logger.getLogger(Timer.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        new ControlGUI().setVisible(true);
        parent.dispose();
    }
}
