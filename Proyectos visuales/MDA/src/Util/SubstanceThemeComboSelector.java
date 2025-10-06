package Util;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.SwingUtilities;
import org.jvnet.substance.SubstanceDefaultComboBoxRenderer;
import org.jvnet.substance.SubstanceLookAndFeel;
import org.jvnet.substance.skin.SkinInfo;
import org.jvnet.substance.skin.SubstanceSkin;
import org.jvnet.substance.theme.ThemeInfo;

/**
 *
 * @author Humberto Rodriguez Avila
 */
public class SubstanceThemeComboSelector extends JComboBox {
  public SubstanceThemeComboSelector(Object[] theme) {
  
    super(theme);
      
    this.setSize(120, 22);
    this.setRenderer(new SubstanceDefaultComboBoxRenderer(this) {
      @Override
      public Component getListCellRendererComponent(JList list,
          Object value, int index, boolean isSelected,
          boolean cellHasFocus) {
        return super.getListCellRendererComponent(list,
            ((ThemeInfo) value).getDisplayName(), index, isSelected,
            cellHasFocus);
      }
    });
    
    this.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        SwingUtilities.invokeLater(new Runnable() {
          @Override
          public void run() {
            SubstanceLookAndFeel.setCurrentTheme(((ThemeInfo) SubstanceThemeComboSelector.this
                    .getSelectedItem()).getClassName());
            SwingUtilities.updateComponentTreeUI(getRootPane());
          }
        });
      }
    });
  }
}

