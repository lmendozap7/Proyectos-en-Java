/*
 * PuzzleView.java
 */

package puzzle;

import org.jdesktop.application.Action;
import org.jdesktop.application.ResourceMap;
import org.jdesktop.application.SingleFrameApplication;
import org.jdesktop.application.FrameView;
import org.jdesktop.application.TaskMonitor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.Timer;
import javax.swing.Icon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JTextField;

/**
 * The application's main frame.
 */
public class PuzzleView extends FrameView {


    ArrayList<Boolean> letras = new ArrayList<Boolean>();

    public PuzzleView(SingleFrameApplication app) {
        super(app);

        initComponents();
       // System.out.println(crucigrama[7][7]);

        // status bar initialization - message timeout, idle icon and busy animation, etc
        ResourceMap resourceMap = getResourceMap();
        int messageTimeout = resourceMap.getInteger("StatusBar.messageTimeout");
        messageTimer = new Timer(messageTimeout, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                statusMessageLabel.setText("");
            }
        });
        messageTimer.setRepeats(false);
        int busyAnimationRate = resourceMap.getInteger("StatusBar.busyAnimationRate");
        for (int i = 0; i < busyIcons.length; i++) {
            busyIcons[i] = resourceMap.getIcon("StatusBar.busyIcons[" + i + "]");
        }
        busyIconTimer = new Timer(busyAnimationRate, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                busyIconIndex = (busyIconIndex + 1) % busyIcons.length;
                statusAnimationLabel.setIcon(busyIcons[busyIconIndex]);
            }
        });
        idleIcon = resourceMap.getIcon("StatusBar.idleIcon");
        statusAnimationLabel.setIcon(idleIcon);
        progressBar.setVisible(false);

        // connecting action tasks to status bar via TaskMonitor
        TaskMonitor taskMonitor = new TaskMonitor(getApplication().getContext());
        taskMonitor.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                String propertyName = evt.getPropertyName();
                if ("started".equals(propertyName)) {
                    if (!busyIconTimer.isRunning()) {
                        statusAnimationLabel.setIcon(busyIcons[0]);
                        busyIconIndex = 0;
                        busyIconTimer.start();
                    }
                    progressBar.setVisible(true);
                    progressBar.setIndeterminate(true);
                } else if ("done".equals(propertyName)) {
                    busyIconTimer.stop();
                    statusAnimationLabel.setIcon(idleIcon);
                    progressBar.setVisible(false);
                    progressBar.setValue(0);
                } else if ("message".equals(propertyName)) {
                    String text = (String)(evt.getNewValue());
                    statusMessageLabel.setText((text == null) ? "" : text);
                    messageTimer.restart();
                } else if ("progress".equals(propertyName)) {
                    int value = (Integer)(evt.getNewValue());
                    progressBar.setVisible(true);
                    progressBar.setIndeterminate(false);
                    progressBar.setValue(value);
                }
            }
        });
    }

    /**Este método se activa cuando se dispara el evento del botón Vaciar.
     *
     */
    @Action
    public void ejecutarVaciar(){
        tx11.setText("");
        tx12.setText("");
        tx13.setText("");
        tx14.setText("");
        tx15.setText("");
        tx16.setText("");
        tx17.setText("");
        tx21.setText("");
        tx23.setText("");
        tx24.setText("");
        tx25.setText("");
        tx26.setText("");
        tx27.setText("");
        tx28.setText("");
        tx31.setText("");
        tx32.setText("");
        tx35.setText("");
        tx36.setText("");
        tx37.setText("");
        tx38.setText("");
        tx42.setText("");
        tx44.setText("");
        tx45.setText("");
        tx46.setText("");
        tx47.setText("");
        tx48.setText("");
        tx51.setText("");
        tx52.setText("");
        tx53.setText("");
        tx54.setText("");
        tx55.setText("");
        tx56.setText("");
        tx57.setText("");
        tx62.setText("");
        tx63.setText("");
        tx65.setText("");
        tx66.setText("");
        tx67.setText("");
        tx71.setText("");
        tx72.setText("");
        tx73.setText("");
        tx75.setText("");
        tx77.setText("");
        tx78.setText("");
        tx81.setText("");
        tx83.setText("");
        tx84.setText("");
        tx85.setText("");
        tx87.setText("");
    }

    /**Este método se activa cuando se dispara el evento del botón Comprobar.
     *
     */
    @Action
    public void ejecutarComprobar(){
        letras.add(tx11.getText().equalsIgnoreCase("a"));
        letras.add(tx12.getText().equalsIgnoreCase("m"));
        letras.add(tx13.getText().equalsIgnoreCase("i"));
        letras.add(tx14.getText().equalsIgnoreCase("s"));
        letras.add(tx15.getText().equalsIgnoreCase("t"));
        letras.add(tx16.getText().equalsIgnoreCase("a"));
        letras.add(tx17.getText().equalsIgnoreCase("d"));
        letras.add(tx21.getText().equalsIgnoreCase("r"));
        letras.add(tx23.getText().equalsIgnoreCase("d"));
        letras.add(tx24.getText().equalsIgnoreCase("i"));
        letras.add(tx25.getText().equalsIgnoreCase("a"));
        letras.add(tx26.getText().equalsIgnoreCase("r"));
        letras.add(tx27.getText().equalsIgnoreCase("i"));
        letras.add(tx28.getText().equalsIgnoreCase("o"));
        letras.add(tx31.getText().equalsIgnoreCase("o"));
        letras.add(tx32.getText().equalsIgnoreCase("i"));
        letras.add(tx35.getText().equalsIgnoreCase("l"));
        letras.add(tx36.getText().equalsIgnoreCase("i"));
        letras.add(tx37.getText().equalsIgnoreCase("a"));
        letras.add(tx38.getText().equalsIgnoreCase("r"));
        letras.add(tx42.getText().equalsIgnoreCase("d"));
        letras.add(tx44.getText().equalsIgnoreCase("s"));
        letras.add(tx45.getText().equalsIgnoreCase("i"));
        letras.add(tx46.getText().equalsIgnoreCase("s"));
        letras.add(tx47.getText().equalsIgnoreCase("m"));
        letras.add(tx48.getText().equalsIgnoreCase("o"));
        letras.add(tx51.getText().equalsIgnoreCase("d"));
        letras.add(tx52.getText().equalsIgnoreCase("e"));
        letras.add(tx53.getText().equalsIgnoreCase("s"));
        letras.add(tx54.getText().equalsIgnoreCase("i"));
        letras.add(tx55.getText().equalsIgnoreCase("s"));
        letras.add(tx56.getText().equalsIgnoreCase("t"));
        letras.add(tx57.getText().equalsIgnoreCase("e"));
        letras.add(tx62.getText().equalsIgnoreCase("a"));
        letras.add(tx63.getText().equalsIgnoreCase("u"));
        letras.add(tx65.getText().equalsIgnoreCase("m"));
        letras.add(tx66.getText().equalsIgnoreCase("a"));
        letras.add(tx67.getText().equalsIgnoreCase("t"));
        letras.add(tx71.getText().equalsIgnoreCase("t"));
        letras.add(tx72.getText().equalsIgnoreCase("r"));
        letras.add(tx73.getText().equalsIgnoreCase("d"));
        letras.add(tx75.getText().equalsIgnoreCase("a"));
        letras.add(tx77.getText().equalsIgnoreCase("r"));
        letras.add(tx78.getText().equalsIgnoreCase("e"));
        letras.add(tx81.getText().equalsIgnoreCase("e"));
        letras.add(tx83.getText().equalsIgnoreCase("a"));
        letras.add(tx84.getText().equalsIgnoreCase("u"));
        letras.add(tx85.getText().equalsIgnoreCase("n"));
        letras.add(tx87.getText().equalsIgnoreCase("o"));


        int correcto = 0;
        for(int i = 0;i < letras.size() ;i++){
            if(letras.get(i)){
                correcto ++ ;
            }
        }
        if(correcto == letras.size()){
            Info info = new Info(null, true);
            info.insertarInformacion("¡¡¡Felicidades el crucigrama ha sido llenado correctamente!!!");
            info.setVisible(true);
        }else{
            Info info = new Info(null, true);
            info.insertarInformacion("El crucigrama no está correctamente llenado");
            info.setVisible(true);
        }
        letras.clear();
    }
    

    /**Este método se activa cuando se dispara el evento del botón Solucionar.
     * 
     */
    @Action
    public void ejecutarSolucionar(){
        tx11.setText("A");
        tx12.setText("M");
        tx13.setText("I");
        tx14.setText("S");
        tx15.setText("T");
        tx16.setText("A");
        tx17.setText("D");
        tx21.setText("R");
        tx23.setText("D");
        tx24.setText("I");
        tx25.setText("A");
        tx26.setText("R");
        tx27.setText("I");
        tx28.setText("O");
        tx31.setText("O");
        tx32.setText("I");
        tx35.setText("L");
        tx36.setText("I");
        tx37.setText("A");
        tx38.setText("R");
        tx42.setText("D");
        tx44.setText("S");
        tx45.setText("I");
        tx46.setText("S");
        tx47.setText("M");
        tx48.setText("O");
        tx51.setText("D");
        tx52.setText("E");
        tx53.setText("S");
        tx54.setText("I");
        tx55.setText("S");
        tx56.setText("T");
        tx57.setText("E");
        tx62.setText("A");
        tx63.setText("U");
        tx65.setText("M");
        tx66.setText("A");
        tx67.setText("T");
        tx71.setText("T");
        tx72.setText("R");
        tx73.setText("D");
        tx75.setText("A");
        tx77.setText("R");
        tx78.setText("E");
        tx81.setText("E");
        tx83.setText("A");
        tx84.setText("U");
        tx85.setText("N");
        tx87.setText("O");
    }

    @Action
    public void showAboutBox() {
        if (aboutBox == null) {
            JFrame mainFrame = PuzzleApp.getApplication().getMainFrame();
            aboutBox = new PuzzleAboutBox(mainFrame);
            aboutBox.setLocationRelativeTo(mainFrame);
        }
        PuzzleApp.getApplication().show(aboutBox);
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLayeredPane1 = new javax.swing.JLayeredPane();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        tx12 = new javax.swing.JTextField();
        tx11 = new javax.swing.JTextField();
        tx13 = new javax.swing.JTextField();
        tx14 = new javax.swing.JTextField();
        tx15 = new javax.swing.JTextField();
        tx16 = new javax.swing.JTextField();
        tx17 = new javax.swing.JTextField();
        tx18 = new javax.swing.JTextField();
        tx21 = new javax.swing.JTextField();
        tx22 = new javax.swing.JTextField();
        tx23 = new javax.swing.JTextField();
        tx24 = new javax.swing.JTextField();
        tx25 = new javax.swing.JTextField();
        tx26 = new javax.swing.JTextField();
        tx27 = new javax.swing.JTextField();
        tx28 = new javax.swing.JTextField();
        tx31 = new javax.swing.JTextField();
        tx32 = new javax.swing.JTextField();
        tx33 = new javax.swing.JTextField();
        tx34 = new javax.swing.JTextField();
        tx35 = new javax.swing.JTextField();
        tx36 = new javax.swing.JTextField();
        tx37 = new javax.swing.JTextField();
        tx38 = new javax.swing.JTextField();
        tx41 = new javax.swing.JTextField();
        tx42 = new javax.swing.JTextField();
        tx43 = new javax.swing.JTextField();
        tx44 = new javax.swing.JTextField();
        tx45 = new javax.swing.JTextField();
        tx46 = new javax.swing.JTextField();
        tx47 = new javax.swing.JTextField();
        tx48 = new javax.swing.JTextField();
        tx57 = new javax.swing.JTextField();
        tx56 = new javax.swing.JTextField();
        tx55 = new javax.swing.JTextField();
        tx54 = new javax.swing.JTextField();
        tx53 = new javax.swing.JTextField();
        tx52 = new javax.swing.JTextField();
        tx51 = new javax.swing.JTextField();
        tx58 = new javax.swing.JTextField();
        tx68 = new javax.swing.JTextField();
        tx67 = new javax.swing.JTextField();
        tx66 = new javax.swing.JTextField();
        tx65 = new javax.swing.JTextField();
        tx64 = new javax.swing.JTextField();
        tx63 = new javax.swing.JTextField();
        tx62 = new javax.swing.JTextField();
        tx61 = new javax.swing.JTextField();
        tx78 = new javax.swing.JTextField();
        tx77 = new javax.swing.JTextField();
        tx76 = new javax.swing.JTextField();
        tx75 = new javax.swing.JTextField();
        tx74 = new javax.swing.JTextField();
        tx73 = new javax.swing.JTextField();
        tx72 = new javax.swing.JTextField();
        tx71 = new javax.swing.JTextField();
        tx88 = new javax.swing.JTextField();
        tx87 = new javax.swing.JTextField();
        tx86 = new javax.swing.JTextField();
        tx85 = new javax.swing.JTextField();
        tx84 = new javax.swing.JTextField();
        tx83 = new javax.swing.JTextField();
        tx82 = new javax.swing.JTextField();
        tx81 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        btVaciar = new javax.swing.JButton();
        btComprobar = new javax.swing.JButton();
        btSolucionar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        menuBar = new javax.swing.JMenuBar();
        javax.swing.JMenu fileMenu = new javax.swing.JMenu();
        javax.swing.JMenuItem exitMenuItem = new javax.swing.JMenuItem();
        javax.swing.JMenu helpMenu = new javax.swing.JMenu();
        javax.swing.JMenuItem aboutMenuItem = new javax.swing.JMenuItem();
        statusPanel = new javax.swing.JPanel();
        javax.swing.JSeparator statusPanelSeparator = new javax.swing.JSeparator();
        statusMessageLabel = new javax.swing.JLabel();
        statusAnimationLabel = new javax.swing.JLabel();
        progressBar = new javax.swing.JProgressBar();

        mainPanel.setName("mainPanel"); // NOI18N

        org.jdesktop.application.ResourceMap resourceMap = org.jdesktop.application.Application.getInstance(puzzle.PuzzleApp.class).getContext().getResourceMap(PuzzleView.class);
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, resourceMap.getColor("jPanel2.border.border.highlightColor"), resourceMap.getColor("jPanel2.border.border.shadowColor")), resourceMap.getString("jPanel2.border.title"), javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), resourceMap.getColor("jPanel2.border.titleColor"))); // NOI18N
        jPanel2.setForeground(resourceMap.getColor("jPanel2.foreground")); // NOI18N
        jPanel2.setName("jPanel2"); // NOI18N

        jScrollPane2.setName("jScrollPane2"); // NOI18N

        jTextArea1.setColumns(20);
        jTextArea1.setEditable(false);
        jTextArea1.setLineWrap(true);
        jTextArea1.setRows(5);
        jTextArea1.setText(resourceMap.getString("preguntas.text")); // NOI18N
        jTextArea1.setName("preguntas"); // NOI18N
        jTextArea1.setOpaque(false);
        jScrollPane2.setViewportView(jTextArea1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 409, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 409, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLayeredPane1.setName("jLayeredPane1"); // NOI18N

        jLabel3.setText(resourceMap.getString("jLabel3.text")); // NOI18N
        jLabel3.setName("jLabel3"); // NOI18N
        jLabel3.setBounds(50, 10, 40, -1);
        jLayeredPane1.add(jLabel3, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel2.setBackground(resourceMap.getColor("jLabel2.background")); // NOI18N
        jLabel2.setText(resourceMap.getString("jLabel2.text")); // NOI18N
        jLabel2.setName("jLabel2"); // NOI18N
        jLabel2.setBounds(10, 10, 40, -1);
        jLayeredPane1.add(jLabel2, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel4.setText(resourceMap.getString("jLabel4.text")); // NOI18N
        jLabel4.setName("jLabel4"); // NOI18N
        jLabel4.setBounds(130, 10, 40, -1);
        jLayeredPane1.add(jLabel4, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel5.setText(resourceMap.getString("jLabel5.text")); // NOI18N
        jLabel5.setName("jLabel5"); // NOI18N
        jLabel5.setBounds(170, 10, 40, -1);
        jLayeredPane1.add(jLabel5, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel6.setText(resourceMap.getString("jLabel6.text")); // NOI18N
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setBounds(210, 10, 40, -1);
        jLayeredPane1.add(jLabel6, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel7.setText(resourceMap.getString("jLabel7.text")); // NOI18N
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setBounds(250, 10, 40, -1);
        jLayeredPane1.add(jLabel7, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel8.setText(resourceMap.getString("jLabel8.text")); // NOI18N
        jLabel8.setName("jLabel8"); // NOI18N
        jLabel8.setBounds(90, 50, 40, -1);
        jLayeredPane1.add(jLabel8, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel9.setText(resourceMap.getString("jLabel9.text")); // NOI18N
        jLabel9.setName("jLabel9"); // NOI18N
        jLabel9.setBounds(290, 50, 40, -1);
        jLayeredPane1.add(jLabel9, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel10.setText(resourceMap.getString("jLabel10.text")); // NOI18N
        jLabel10.setName("jLabel10"); // NOI18N
        jLabel10.setBounds(10, 90, 40, -1);
        jLayeredPane1.add(jLabel10, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel11.setText(resourceMap.getString("jLabel11.text")); // NOI18N
        jLabel11.setName("jLabel11"); // NOI18N
        jLabel11.setBounds(50, 90, 40, -1);
        jLayeredPane1.add(jLabel11, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel12.setText(resourceMap.getString("jLabel12.text")); // NOI18N
        jLabel12.setName("jLabel12"); // NOI18N
        jLabel12.setBounds(170, 90, 40, -1);
        jLayeredPane1.add(jLabel12, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel13.setText(resourceMap.getString("jLabel13.text")); // NOI18N
        jLabel13.setName("jLabel13"); // NOI18N
        jLabel13.setBounds(130, 130, 40, -1);
        jLayeredPane1.add(jLabel13, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel14.setText(resourceMap.getString("jLabel14.text")); // NOI18N
        jLabel14.setName("jLabel14"); // NOI18N
        jLabel14.setBounds(10, 170, 40, -1);
        jLayeredPane1.add(jLabel14, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel15.setText(resourceMap.getString("jLabel15.text")); // NOI18N
        jLabel15.setName("jLabel15"); // NOI18N
        jLabel15.setBounds(90, 170, 40, -1);
        jLayeredPane1.add(jLabel15, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel16.setText(resourceMap.getString("jLabel16.text")); // NOI18N
        jLabel16.setName("jLabel16"); // NOI18N
        jLabel16.setBounds(50, 210, 40, -1);
        jLayeredPane1.add(jLabel16, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel17.setText(resourceMap.getString("jLabel17.text")); // NOI18N
        jLabel17.setName("jLabel17"); // NOI18N
        jLabel17.setBounds(170, 210, 40, -1);
        jLayeredPane1.add(jLabel17, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel18.setText(resourceMap.getString("jLabel18.text")); // NOI18N
        jLabel18.setName("jLabel18"); // NOI18N
        jLabel18.setBounds(10, 250, 40, -1);
        jLayeredPane1.add(jLabel18, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel19.setText(resourceMap.getString("jLabel19.text")); // NOI18N
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setBounds(250, 250, 40, -1);
        jLayeredPane1.add(jLabel19, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel20.setText(resourceMap.getString("jLabel20.text")); // NOI18N
        jLabel20.setName("jLabel20"); // NOI18N
        jLabel20.setBounds(90, 290, 40, -1);
        jLayeredPane1.add(jLabel20, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jLabel21.setText(resourceMap.getString("jLabel21.text")); // NOI18N
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setBounds(90, 10, 40, -1);
        jLayeredPane1.add(jLabel21, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx12.setBackground(resourceMap.getColor("tx12.background")); // NOI18N
        tx12.setText(resourceMap.getString("tx12.text")); // NOI18N
        tx12.setName("tx12"); // NOI18N
        tx12.setOpaque(false);
        tx12.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx12KeyReleased(evt);
            }
        });
        tx12.setBounds(50, 10, 40, 40);
        jLayeredPane1.add(tx12, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx11.setText(resourceMap.getString("tx11.text")); // NOI18N
        tx11.setAlignmentX(1.0F);
        tx11.setAlignmentY(1.0F);
        tx11.setName("tx11"); // NOI18N
        tx11.setOpaque(false);
        tx11.setPreferredSize(new java.awt.Dimension(60, 60));
        tx11.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx11KeyReleased(evt);
            }
        });
        tx11.setBounds(10, 10, 40, 40);
        jLayeredPane1.add(tx11, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx13.setText(resourceMap.getString("tx13.text")); // NOI18N
        tx13.setName("tx13"); // NOI18N
        tx13.setOpaque(false);
        tx13.setPreferredSize(new java.awt.Dimension(60, 60));
        tx13.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx13KeyReleased(evt);
            }
        });
        tx13.setBounds(90, 10, 40, 40);
        jLayeredPane1.add(tx13, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx14.setText(resourceMap.getString("tx14.text")); // NOI18N
        tx14.setName("tx14"); // NOI18N
        tx14.setOpaque(false);
        tx14.setPreferredSize(new java.awt.Dimension(60, 60));
        tx14.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx14KeyReleased(evt);
            }
        });
        tx14.setBounds(130, 10, 40, 40);
        jLayeredPane1.add(tx14, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx15.setText(resourceMap.getString("tx15.text")); // NOI18N
        tx15.setName("tx15"); // NOI18N
        tx15.setOpaque(false);
        tx15.setPreferredSize(new java.awt.Dimension(60, 60));
        tx15.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx15KeyReleased(evt);
            }
        });
        tx15.setBounds(170, 10, 40, 40);
        jLayeredPane1.add(tx15, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx16.setText(resourceMap.getString("tx16.text")); // NOI18N
        tx16.setName("tx16"); // NOI18N
        tx16.setOpaque(false);
        tx16.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx16KeyReleased(evt);
            }
        });
        tx16.setBounds(210, 10, 40, 40);
        jLayeredPane1.add(tx16, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx17.setText(resourceMap.getString("tx17.text")); // NOI18N
        tx17.setName("tx17"); // NOI18N
        tx17.setOpaque(false);
        tx17.setPreferredSize(new java.awt.Dimension(60, 60));
        tx17.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx17KeyReleased(evt);
            }
        });
        tx17.setBounds(250, 10, 40, 40);
        jLayeredPane1.add(tx17, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx18.setBackground(resourceMap.getColor("tx18.background")); // NOI18N
        tx18.setEditable(false);
        tx18.setText(resourceMap.getString("tx18.text")); // NOI18N
        tx18.setName("tx18"); // NOI18N
        tx18.setPreferredSize(new java.awt.Dimension(60, 60));
        tx18.setBounds(290, 10, 40, 40);
        jLayeredPane1.add(tx18, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx21.setText(resourceMap.getString("tx21.text")); // NOI18N
        tx21.setName("tx21"); // NOI18N
        tx21.setOpaque(false);
        tx21.setPreferredSize(new java.awt.Dimension(60, 60));
        tx21.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx21KeyReleased(evt);
            }
        });
        tx21.setBounds(10, 50, 40, 40);
        jLayeredPane1.add(tx21, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx22.setBackground(resourceMap.getColor("tx22.background")); // NOI18N
        tx22.setEditable(false);
        tx22.setText(resourceMap.getString("tx22.text")); // NOI18N
        tx22.setName("tx22"); // NOI18N
        tx22.setBounds(50, 50, 40, 40);
        jLayeredPane1.add(tx22, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx23.setText(resourceMap.getString("tx23.text")); // NOI18N
        tx23.setName("tx23"); // NOI18N
        tx23.setOpaque(false);
        tx23.setPreferredSize(new java.awt.Dimension(60, 60));
        tx23.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx23KeyReleased(evt);
            }
        });
        tx23.setBounds(90, 50, 40, 40);
        jLayeredPane1.add(tx23, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx24.setText(resourceMap.getString("tx24.text")); // NOI18N
        tx24.setName("tx24"); // NOI18N
        tx24.setOpaque(false);
        tx24.setPreferredSize(new java.awt.Dimension(60, 60));
        tx24.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx24KeyReleased(evt);
            }
        });
        tx24.setBounds(130, 50, 40, 40);
        jLayeredPane1.add(tx24, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx25.setText(resourceMap.getString("tx25.text")); // NOI18N
        tx25.setName("tx25"); // NOI18N
        tx25.setOpaque(false);
        tx25.setPreferredSize(new java.awt.Dimension(60, 60));
        tx25.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx25KeyReleased(evt);
            }
        });
        tx25.setBounds(170, 50, 40, 40);
        jLayeredPane1.add(tx25, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx26.setText(resourceMap.getString("tx26.text")); // NOI18N
        tx26.setName("tx26"); // NOI18N
        tx26.setOpaque(false);
        tx26.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx26KeyReleased(evt);
            }
        });
        tx26.setBounds(210, 50, 40, 40);
        jLayeredPane1.add(tx26, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx27.setText(resourceMap.getString("tx27.text")); // NOI18N
        tx27.setName("tx27"); // NOI18N
        tx27.setOpaque(false);
        tx27.setPreferredSize(new java.awt.Dimension(60, 60));
        tx27.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx27KeyReleased(evt);
            }
        });
        tx27.setBounds(250, 50, 40, 40);
        jLayeredPane1.add(tx27, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx28.setText(resourceMap.getString("tx28.text")); // NOI18N
        tx28.setName("tx28"); // NOI18N
        tx28.setOpaque(false);
        tx28.setPreferredSize(new java.awt.Dimension(60, 60));
        tx28.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx28KeyReleased(evt);
            }
        });
        tx28.setBounds(290, 50, 40, 40);
        jLayeredPane1.add(tx28, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx31.setText(resourceMap.getString("tx31.text")); // NOI18N
        tx31.setName("tx31"); // NOI18N
        tx31.setOpaque(false);
        tx31.setPreferredSize(new java.awt.Dimension(60, 60));
        tx31.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx31KeyReleased(evt);
            }
        });
        tx31.setBounds(10, 90, 40, 40);
        jLayeredPane1.add(tx31, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx32.setText(resourceMap.getString("tx32.text")); // NOI18N
        tx32.setName("tx32"); // NOI18N
        tx32.setOpaque(false);
        tx32.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx32KeyReleased(evt);
            }
        });
        tx32.setBounds(50, 90, 40, 40);
        jLayeredPane1.add(tx32, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx33.setBackground(resourceMap.getColor("tx33.background")); // NOI18N
        tx33.setEditable(false);
        tx33.setText(resourceMap.getString("tx33.text")); // NOI18N
        tx33.setName("tx33"); // NOI18N
        tx33.setPreferredSize(new java.awt.Dimension(60, 60));
        tx33.setBounds(90, 90, 40, 40);
        jLayeredPane1.add(tx33, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx34.setBackground(resourceMap.getColor("tx34.background")); // NOI18N
        tx34.setEditable(false);
        tx34.setText(resourceMap.getString("tx34.text")); // NOI18N
        tx34.setName("tx34"); // NOI18N
        tx34.setPreferredSize(new java.awt.Dimension(60, 60));
        tx34.setBounds(130, 90, 40, 40);
        jLayeredPane1.add(tx34, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx35.setText(resourceMap.getString("tx35.text")); // NOI18N
        tx35.setName("tx35"); // NOI18N
        tx35.setOpaque(false);
        tx35.setPreferredSize(new java.awt.Dimension(60, 60));
        tx35.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx35KeyReleased(evt);
            }
        });
        tx35.setBounds(170, 90, 40, 40);
        jLayeredPane1.add(tx35, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx36.setText(resourceMap.getString("tx36.text")); // NOI18N
        tx36.setName("tx36"); // NOI18N
        tx36.setOpaque(false);
        tx36.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx36KeyReleased(evt);
            }
        });
        tx36.setBounds(210, 90, 40, 40);
        jLayeredPane1.add(tx36, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx37.setText(resourceMap.getString("tx37.text")); // NOI18N
        tx37.setName("tx37"); // NOI18N
        tx37.setOpaque(false);
        tx37.setPreferredSize(new java.awt.Dimension(60, 60));
        tx37.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx37KeyReleased(evt);
            }
        });
        tx37.setBounds(250, 90, 40, 40);
        jLayeredPane1.add(tx37, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx38.setText(resourceMap.getString("tx38.text")); // NOI18N
        tx38.setName("tx38"); // NOI18N
        tx38.setOpaque(false);
        tx38.setPreferredSize(new java.awt.Dimension(60, 60));
        tx38.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx38KeyReleased(evt);
            }
        });
        tx38.setBounds(290, 90, 40, 40);
        jLayeredPane1.add(tx38, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx41.setBackground(resourceMap.getColor("tx41.background")); // NOI18N
        tx41.setEditable(false);
        tx41.setText(resourceMap.getString("tx41.text")); // NOI18N
        tx41.setName("tx41"); // NOI18N
        tx41.setPreferredSize(new java.awt.Dimension(60, 60));
        tx41.setBounds(10, 130, 40, 40);
        jLayeredPane1.add(tx41, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx42.setText(resourceMap.getString("tx42.text")); // NOI18N
        tx42.setName("tx42"); // NOI18N
        tx42.setOpaque(false);
        tx42.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx42KeyReleased(evt);
            }
        });
        tx42.setBounds(50, 130, 40, 40);
        jLayeredPane1.add(tx42, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx43.setBackground(resourceMap.getColor("tx43.background")); // NOI18N
        tx43.setEditable(false);
        tx43.setText(resourceMap.getString("tx43.text")); // NOI18N
        tx43.setName("tx43"); // NOI18N
        tx43.setPreferredSize(new java.awt.Dimension(60, 60));
        tx43.setBounds(90, 130, 40, 40);
        jLayeredPane1.add(tx43, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx44.setText(resourceMap.getString("tx44.text")); // NOI18N
        tx44.setName("tx44"); // NOI18N
        tx44.setOpaque(false);
        tx44.setPreferredSize(new java.awt.Dimension(60, 60));
        tx44.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx44KeyReleased(evt);
            }
        });
        tx44.setBounds(130, 130, 40, 40);
        jLayeredPane1.add(tx44, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx45.setText(resourceMap.getString("tx45.text")); // NOI18N
        tx45.setName("tx45"); // NOI18N
        tx45.setOpaque(false);
        tx45.setPreferredSize(new java.awt.Dimension(60, 60));
        tx45.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx45KeyReleased(evt);
            }
        });
        tx45.setBounds(170, 130, 40, 40);
        jLayeredPane1.add(tx45, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx46.setText(resourceMap.getString("tx46.text")); // NOI18N
        tx46.setName("tx46"); // NOI18N
        tx46.setOpaque(false);
        tx46.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx46KeyReleased(evt);
            }
        });
        tx46.setBounds(210, 130, 40, 40);
        jLayeredPane1.add(tx46, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx47.setText(resourceMap.getString("tx47.text")); // NOI18N
        tx47.setName("tx47"); // NOI18N
        tx47.setOpaque(false);
        tx47.setPreferredSize(new java.awt.Dimension(60, 60));
        tx47.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx47KeyReleased(evt);
            }
        });
        tx47.setBounds(250, 130, 40, 40);
        jLayeredPane1.add(tx47, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx48.setText(resourceMap.getString("tx48.text")); // NOI18N
        tx48.setName("tx48"); // NOI18N
        tx48.setOpaque(false);
        tx48.setPreferredSize(new java.awt.Dimension(60, 60));
        tx48.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx48KeyReleased(evt);
            }
        });
        tx48.setBounds(290, 130, 40, 40);
        jLayeredPane1.add(tx48, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx57.setText(resourceMap.getString("tx57.text")); // NOI18N
        tx57.setName("tx57"); // NOI18N
        tx57.setOpaque(false);
        tx57.setPreferredSize(new java.awt.Dimension(60, 60));
        tx57.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx57KeyReleased(evt);
            }
        });
        tx57.setBounds(250, 170, 40, 40);
        jLayeredPane1.add(tx57, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx56.setText(resourceMap.getString("tx56.text")); // NOI18N
        tx56.setName("tx56"); // NOI18N
        tx56.setOpaque(false);
        tx56.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx56KeyReleased(evt);
            }
        });
        tx56.setBounds(210, 170, 40, 40);
        jLayeredPane1.add(tx56, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx55.setText(resourceMap.getString("tx55.text")); // NOI18N
        tx55.setName("tx55"); // NOI18N
        tx55.setOpaque(false);
        tx55.setPreferredSize(new java.awt.Dimension(60, 60));
        tx55.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx55KeyReleased(evt);
            }
        });
        tx55.setBounds(170, 170, 40, 40);
        jLayeredPane1.add(tx55, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx54.setText(resourceMap.getString("tx54.text")); // NOI18N
        tx54.setName("tx54"); // NOI18N
        tx54.setOpaque(false);
        tx54.setPreferredSize(new java.awt.Dimension(60, 60));
        tx54.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx54KeyReleased(evt);
            }
        });
        tx54.setBounds(130, 170, 40, 40);
        jLayeredPane1.add(tx54, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx53.setText(resourceMap.getString("tx53.text")); // NOI18N
        tx53.setName("tx53"); // NOI18N
        tx53.setOpaque(false);
        tx53.setPreferredSize(new java.awt.Dimension(60, 60));
        tx53.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx53KeyReleased(evt);
            }
        });
        tx53.setBounds(90, 170, 40, 40);
        jLayeredPane1.add(tx53, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx52.setText(resourceMap.getString("tx52.text")); // NOI18N
        tx52.setName("tx52"); // NOI18N
        tx52.setOpaque(false);
        tx52.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx52KeyReleased(evt);
            }
        });
        tx52.setBounds(50, 170, 40, 40);
        jLayeredPane1.add(tx52, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx51.setText(resourceMap.getString("tx51.text")); // NOI18N
        tx51.setName("tx51"); // NOI18N
        tx51.setOpaque(false);
        tx51.setPreferredSize(new java.awt.Dimension(60, 60));
        tx51.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx51KeyReleased(evt);
            }
        });
        tx51.setBounds(10, 170, 40, 40);
        jLayeredPane1.add(tx51, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx58.setBackground(resourceMap.getColor("tx58.background")); // NOI18N
        tx58.setEditable(false);
        tx58.setText(resourceMap.getString("tx58.text")); // NOI18N
        tx58.setName("tx58"); // NOI18N
        tx58.setPreferredSize(new java.awt.Dimension(60, 60));
        tx58.setBounds(290, 170, 40, 40);
        jLayeredPane1.add(tx58, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx68.setBackground(resourceMap.getColor("tx68.background")); // NOI18N
        tx68.setEditable(false);
        tx68.setText(resourceMap.getString("tx68.text")); // NOI18N
        tx68.setName("tx68"); // NOI18N
        tx68.setPreferredSize(new java.awt.Dimension(60, 60));
        tx68.setBounds(290, 210, 40, 40);
        jLayeredPane1.add(tx68, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx67.setText(resourceMap.getString("tx67.text")); // NOI18N
        tx67.setName("tx67"); // NOI18N
        tx67.setOpaque(false);
        tx67.setPreferredSize(new java.awt.Dimension(60, 60));
        tx67.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx67KeyReleased(evt);
            }
        });
        tx67.setBounds(250, 210, 40, 40);
        jLayeredPane1.add(tx67, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx66.setText(resourceMap.getString("tx66.text")); // NOI18N
        tx66.setName("tx66"); // NOI18N
        tx66.setOpaque(false);
        tx66.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx66KeyReleased(evt);
            }
        });
        tx66.setBounds(210, 210, 40, 40);
        jLayeredPane1.add(tx66, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx65.setText(resourceMap.getString("tx65.text")); // NOI18N
        tx65.setName("tx65"); // NOI18N
        tx65.setOpaque(false);
        tx65.setPreferredSize(new java.awt.Dimension(60, 60));
        tx65.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx65KeyReleased(evt);
            }
        });
        tx65.setBounds(170, 210, 40, 40);
        jLayeredPane1.add(tx65, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx64.setBackground(resourceMap.getColor("tx64.background")); // NOI18N
        tx64.setEditable(false);
        tx64.setText(resourceMap.getString("tx64.text")); // NOI18N
        tx64.setName("tx64"); // NOI18N
        tx64.setPreferredSize(new java.awt.Dimension(60, 60));
        tx64.setBounds(130, 210, 40, 40);
        jLayeredPane1.add(tx64, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx63.setText(resourceMap.getString("tx63.text")); // NOI18N
        tx63.setName("tx63"); // NOI18N
        tx63.setOpaque(false);
        tx63.setPreferredSize(new java.awt.Dimension(60, 60));
        tx63.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx63KeyReleased(evt);
            }
        });
        tx63.setBounds(90, 210, 40, 40);
        jLayeredPane1.add(tx63, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx62.setText(resourceMap.getString("tx62.text")); // NOI18N
        tx62.setName("tx62"); // NOI18N
        tx62.setOpaque(false);
        tx62.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx62KeyReleased(evt);
            }
        });
        tx62.setBounds(50, 210, 40, 40);
        jLayeredPane1.add(tx62, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx61.setBackground(resourceMap.getColor("tx61.background")); // NOI18N
        tx61.setEditable(false);
        tx61.setText(resourceMap.getString("tx61.text")); // NOI18N
        tx61.setName("tx61"); // NOI18N
        tx61.setPreferredSize(new java.awt.Dimension(60, 60));
        tx61.setBounds(10, 210, 40, 40);
        jLayeredPane1.add(tx61, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx78.setText(resourceMap.getString("tx78.text")); // NOI18N
        tx78.setName("tx78"); // NOI18N
        tx78.setOpaque(false);
        tx78.setPreferredSize(new java.awt.Dimension(60, 60));
        tx78.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx78KeyReleased(evt);
            }
        });
        tx78.setBounds(290, 250, 40, 40);
        jLayeredPane1.add(tx78, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx77.setText(resourceMap.getString("tx77.text")); // NOI18N
        tx77.setName("tx77"); // NOI18N
        tx77.setOpaque(false);
        tx77.setPreferredSize(new java.awt.Dimension(60, 60));
        tx77.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx77KeyReleased(evt);
            }
        });
        tx77.setBounds(250, 250, 40, 40);
        jLayeredPane1.add(tx77, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx76.setBackground(resourceMap.getColor("tx76.background")); // NOI18N
        tx76.setEditable(false);
        tx76.setText(resourceMap.getString("tx76.text")); // NOI18N
        tx76.setName("tx76"); // NOI18N
        tx76.setBounds(210, 250, 40, 40);
        jLayeredPane1.add(tx76, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx75.setText(resourceMap.getString("tx75.text")); // NOI18N
        tx75.setName("tx75"); // NOI18N
        tx75.setOpaque(false);
        tx75.setPreferredSize(new java.awt.Dimension(60, 60));
        tx75.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx75KeyReleased(evt);
            }
        });
        tx75.setBounds(170, 250, 40, 40);
        jLayeredPane1.add(tx75, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx74.setBackground(resourceMap.getColor("tx74.background")); // NOI18N
        tx74.setEditable(false);
        tx74.setText(resourceMap.getString("tx74.text")); // NOI18N
        tx74.setName("tx74"); // NOI18N
        tx74.setPreferredSize(new java.awt.Dimension(60, 60));
        tx74.setBounds(130, 250, 40, 40);
        jLayeredPane1.add(tx74, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx73.setText(resourceMap.getString("tx73.text")); // NOI18N
        tx73.setName("tx73"); // NOI18N
        tx73.setOpaque(false);
        tx73.setPreferredSize(new java.awt.Dimension(60, 60));
        tx73.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx73KeyReleased(evt);
            }
        });
        tx73.setBounds(90, 250, 40, 40);
        jLayeredPane1.add(tx73, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx72.setText(resourceMap.getString("tx72.text")); // NOI18N
        tx72.setName("tx72"); // NOI18N
        tx72.setOpaque(false);
        tx72.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx72KeyReleased(evt);
            }
        });
        tx72.setBounds(50, 250, 40, 40);
        jLayeredPane1.add(tx72, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx71.setText(resourceMap.getString("tx71.text")); // NOI18N
        tx71.setName("tx71"); // NOI18N
        tx71.setOpaque(false);
        tx71.setPreferredSize(new java.awt.Dimension(60, 60));
        tx71.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx71KeyReleased(evt);
            }
        });
        tx71.setBounds(10, 250, 40, 40);
        jLayeredPane1.add(tx71, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx88.setBackground(resourceMap.getColor("tx88.background")); // NOI18N
        tx88.setEditable(false);
        tx88.setText(resourceMap.getString("tx88.text")); // NOI18N
        tx88.setName("tx88"); // NOI18N
        tx88.setPreferredSize(new java.awt.Dimension(60, 60));
        tx88.setBounds(290, 290, 40, 40);
        jLayeredPane1.add(tx88, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx87.setText(resourceMap.getString("tx87.text")); // NOI18N
        tx87.setName("tx87"); // NOI18N
        tx87.setOpaque(false);
        tx87.setPreferredSize(new java.awt.Dimension(60, 60));
        tx87.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx87KeyReleased(evt);
            }
        });
        tx87.setBounds(250, 290, 40, 40);
        jLayeredPane1.add(tx87, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx86.setBackground(resourceMap.getColor("tx86.background")); // NOI18N
        tx86.setEditable(false);
        tx86.setText(resourceMap.getString("tx86.text")); // NOI18N
        tx86.setName("tx86"); // NOI18N
        tx86.setBounds(210, 290, 40, 40);
        jLayeredPane1.add(tx86, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx85.setText(resourceMap.getString("tx85.text")); // NOI18N
        tx85.setName("tx85"); // NOI18N
        tx85.setOpaque(false);
        tx85.setPreferredSize(new java.awt.Dimension(60, 60));
        tx85.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx85KeyReleased(evt);
            }
        });
        tx85.setBounds(170, 290, 40, 40);
        jLayeredPane1.add(tx85, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx84.setText(resourceMap.getString("tx84.text")); // NOI18N
        tx84.setName("tx84"); // NOI18N
        tx84.setOpaque(false);
        tx84.setPreferredSize(new java.awt.Dimension(60, 60));
        tx84.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx84KeyReleased(evt);
            }
        });
        tx84.setBounds(130, 290, 40, 40);
        jLayeredPane1.add(tx84, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx83.setText(resourceMap.getString("tx83.text")); // NOI18N
        tx83.setName("tx83"); // NOI18N
        tx83.setOpaque(false);
        tx83.setPreferredSize(new java.awt.Dimension(60, 60));
        tx83.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx83KeyReleased(evt);
            }
        });
        tx83.setBounds(90, 290, 40, 40);
        jLayeredPane1.add(tx83, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx82.setBackground(resourceMap.getColor("tx82.background")); // NOI18N
        tx82.setEditable(false);
        tx82.setText(resourceMap.getString("tx82.text")); // NOI18N
        tx82.setName("tx82"); // NOI18N
        tx82.setBounds(50, 290, 40, 40);
        jLayeredPane1.add(tx82, javax.swing.JLayeredPane.DEFAULT_LAYER);

        tx81.setText(resourceMap.getString("tx81.text")); // NOI18N
        tx81.setName("tx81"); // NOI18N
        tx81.setOpaque(false);
        tx81.setPreferredSize(new java.awt.Dimension(60, 60));
        tx81.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tx81KeyReleased(evt);
            }
        });
        tx81.setBounds(10, 290, 40, 40);
        jLayeredPane1.add(tx81, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, resourceMap.getColor("jPanel1.border.border.highlightColor"), resourceMap.getColor("jPanel1.border.border.shadowColor")), resourceMap.getString("jPanel1.border.title"), javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), resourceMap.getColor("jPanel1.border.titleColor"))); // NOI18N
        jPanel1.setName("jPanel1"); // NOI18N

        javax.swing.ActionMap actionMap = org.jdesktop.application.Application.getInstance(puzzle.PuzzleApp.class).getContext().getActionMap(PuzzleView.class, this);
        btVaciar.setAction(actionMap.get("ejecutarVaciar")); // NOI18N
        btVaciar.setFont(resourceMap.getFont("btVaciar.font")); // NOI18N
        btVaciar.setText(resourceMap.getString("btVaciar.text")); // NOI18N
        btVaciar.setName("btVaciar"); // NOI18N
        btVaciar.setOpaque(false);

        btComprobar.setAction(actionMap.get("ejecutarComprobar")); // NOI18N
        btComprobar.setFont(resourceMap.getFont("btComprobar.font")); // NOI18N
        btComprobar.setText(resourceMap.getString("btComprobar.text")); // NOI18N
        btComprobar.setName("btComprobar"); // NOI18N

        btSolucionar.setAction(actionMap.get("ejecutarSolucionar")); // NOI18N
        btSolucionar.setFont(resourceMap.getFont("btSolucionar.font")); // NOI18N
        btSolucionar.setText(resourceMap.getString("btSolucionar.text")); // NOI18N
        btSolucionar.setName("btSolucionar"); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btVaciar, javax.swing.GroupLayout.DEFAULT_SIZE, 77, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btComprobar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btSolucionar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btVaciar)
                    .addComponent(btSolucionar)
                    .addComponent(btComprobar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.setText(resourceMap.getString("jLabel1.text")); // NOI18N
        jLabel1.setName("jLabel1"); // NOI18N

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLayeredPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 341, Short.MAX_VALUE)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(jLabel1)))
                .addGap(799, 799, 799))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLayeredPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 342, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(22, 22, 22))
        );

        menuBar.setName("menuBar"); // NOI18N

        fileMenu.setText(resourceMap.getString("fileMenu.text")); // NOI18N
        fileMenu.setName("fileMenu"); // NOI18N

        exitMenuItem.setAction(actionMap.get("quit")); // NOI18N
        exitMenuItem.setText(resourceMap.getString("exitMenuItem.text")); // NOI18N
        exitMenuItem.setName("exitMenuItem"); // NOI18N
        fileMenu.add(exitMenuItem);

        menuBar.add(fileMenu);

        helpMenu.setText(resourceMap.getString("helpMenu.text")); // NOI18N
        helpMenu.setName("helpMenu"); // NOI18N

        aboutMenuItem.setAction(actionMap.get("showAboutBox")); // NOI18N
        aboutMenuItem.setText(resourceMap.getString("aboutMenuItem.text")); // NOI18N
        aboutMenuItem.setName("aboutMenuItem"); // NOI18N
        helpMenu.add(aboutMenuItem);

        menuBar.add(helpMenu);

        statusPanel.setName("statusPanel"); // NOI18N

        statusPanelSeparator.setName("statusPanelSeparator"); // NOI18N

        statusMessageLabel.setName("statusMessageLabel"); // NOI18N

        statusAnimationLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        statusAnimationLabel.setName("statusAnimationLabel"); // NOI18N

        progressBar.setName("progressBar"); // NOI18N

        javax.swing.GroupLayout statusPanelLayout = new javax.swing.GroupLayout(statusPanel);
        statusPanel.setLayout(statusPanelLayout);
        statusPanelLayout.setHorizontalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(statusPanelSeparator, javax.swing.GroupLayout.DEFAULT_SIZE, 1624, Short.MAX_VALUE)
            .addGroup(statusPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(statusMessageLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1454, Short.MAX_VALUE)
                .addComponent(progressBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(statusAnimationLabel)
                .addContainerGap())
        );
        statusPanelLayout.setVerticalGroup(
            statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusPanelLayout.createSequentialGroup()
                .addComponent(statusPanelSeparator, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(statusPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(statusMessageLabel)
                    .addComponent(statusAnimationLabel)
                    .addComponent(progressBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3))
        );

        setComponent(mainPanel);
        setMenuBar(menuBar);
        setStatusBar(statusPanel);
    }// </editor-fold>//GEN-END:initComponents

    private void tx11KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx11KeyReleased
        if(tx11.getText().length() > 1 || Character.isDigit(tx11.getText().charAt(0))){
            tx11.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx11KeyReleased

    private void tx12KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx12KeyReleased
        if(tx12.getText().length() > 1 || Character.isDigit(tx12.getText().charAt(0))){
            tx12.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx12KeyReleased

    private void tx13KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx13KeyReleased
        if(tx13.getText().length() > 1 || Character.isDigit(tx13.getText().charAt(0))){
            tx13.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx13KeyReleased

    private void tx14KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx14KeyReleased
        if(tx14.getText().length() > 1 || Character.isDigit(tx14.getText().charAt(0))){
            tx14.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx14KeyReleased

    private void tx15KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx15KeyReleased
        if(tx15.getText().length() > 1 || Character.isDigit(tx15.getText().charAt(0))){
            tx15.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx15KeyReleased

    private void tx16KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx16KeyReleased
        if(tx16.getText().length() > 1 || Character.isDigit(tx16.getText().charAt(0))){
            tx16.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx16KeyReleased

    private void tx17KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx17KeyReleased
        if(tx17.getText().length() > 1 || Character.isDigit(tx17.getText().charAt(0))){
            tx17.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx17KeyReleased

    private void tx21KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx21KeyReleased
        if(tx21.getText().length() > 1 || Character.isDigit(tx21.getText().charAt(0))){
            tx21.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx21KeyReleased

    private void tx23KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx23KeyReleased
        if(tx23.getText().length() > 1 || Character.isDigit(tx23.getText().charAt(0))){
            tx23.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx23KeyReleased

    private void tx24KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx24KeyReleased
        if(tx24.getText().length() > 1 || Character.isDigit(tx24.getText().charAt(0))){
            tx24.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx24KeyReleased

    private void tx25KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx25KeyReleased
        if(tx25.getText().length() > 1 || Character.isDigit(tx25.getText().charAt(0))){
            tx25.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx25KeyReleased

    private void tx26KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx26KeyReleased
        if(tx26.getText().length() > 1 || Character.isDigit(tx26.getText().charAt(0))){
            tx26.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx26KeyReleased

    private void tx27KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx27KeyReleased
        if(tx27.getText().length() > 1 || Character.isDigit(tx27.getText().charAt(0))){
            tx27.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx27KeyReleased

    private void tx28KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx28KeyReleased
        if(tx28.getText().length() > 1 || Character.isDigit(tx28.getText().charAt(0))){
            tx28.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx28KeyReleased

    private void tx31KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx31KeyReleased
        if(tx31.getText().length() > 1 || Character.isDigit(tx31.getText().charAt(0))){
            tx31.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx31KeyReleased

    private void tx32KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx32KeyReleased
        if(tx32.getText().length() > 1 || Character.isDigit(tx32.getText().charAt(0))){
            tx32.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx32KeyReleased

    private void tx35KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx35KeyReleased
        if(tx35.getText().length() > 1 || Character.isDigit(tx35.getText().charAt(0))){
            tx35.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx35KeyReleased

    private void tx36KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx36KeyReleased
        if(tx36.getText().length() > 1 || Character.isDigit(tx36.getText().charAt(0))){
            tx36.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx36KeyReleased

    private void tx37KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx37KeyReleased
        if(tx37.getText().length() > 1 || Character.isDigit(tx37.getText().charAt(0))){
            tx37.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx37KeyReleased

    private void tx38KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx38KeyReleased
        if(tx38.getText().length() > 1 || Character.isDigit(tx38.getText().charAt(0))){
            tx38.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx38KeyReleased

    private void tx42KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx42KeyReleased
        if(tx42.getText().length() > 1 || Character.isDigit(tx42.getText().charAt(0))){
            tx42.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx42KeyReleased

    private void tx44KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx44KeyReleased
        if(tx44.getText().length() > 1 || Character.isDigit(tx44.getText().charAt(0))){
            tx44.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx44KeyReleased

    private void tx45KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx45KeyReleased
        if(tx45.getText().length() > 1 || Character.isDigit(tx45.getText().charAt(0))){
            tx45.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx45KeyReleased

    private void tx46KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx46KeyReleased
        if(tx46.getText().length() > 1 || Character.isDigit(tx46.getText().charAt(0))){
            tx46.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx46KeyReleased

    private void tx47KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx47KeyReleased
        if(tx47.getText().length() > 1 || Character.isDigit(tx47.getText().charAt(0))){
            tx47.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx47KeyReleased

    private void tx48KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx48KeyReleased
        if(tx48.getText().length() > 1 || Character.isDigit(tx48.getText().charAt(0))){
            tx48.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx48KeyReleased

    private void tx57KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx57KeyReleased
        if(tx57.getText().length() > 1 || Character.isDigit(tx57.getText().charAt(0))){
            tx57.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx57KeyReleased

    private void tx56KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx56KeyReleased
        if(tx56.getText().length() > 1 || Character.isDigit(tx56.getText().charAt(0))){
            tx56.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx56KeyReleased

    private void tx55KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx55KeyReleased
        if(tx55.getText().length() > 1 || Character.isDigit(tx55.getText().charAt(0))){
            tx55.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx55KeyReleased

    private void tx54KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx54KeyReleased
        if(tx54.getText().length() > 1 || Character.isDigit(tx54.getText().charAt(0))){
            tx54.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx54KeyReleased

    private void tx53KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx53KeyReleased
        if(tx53.getText().length() > 1 || Character.isDigit(tx53.getText().charAt(0))){
            tx53.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx53KeyReleased

    private void tx52KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx52KeyReleased
        if(tx52.getText().length() > 1 || Character.isDigit(tx52.getText().charAt(0))){
            tx52.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx52KeyReleased

    private void tx51KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx51KeyReleased
        if(tx51.getText().length() > 1 || Character.isDigit(tx51.getText().charAt(0))){
            tx51.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx51KeyReleased

    private void tx67KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx67KeyReleased
        if(tx67.getText().length() > 1 || Character.isDigit(tx67.getText().charAt(0))){
            tx67.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx67KeyReleased

    private void tx66KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx66KeyReleased
        if(tx66.getText().length() > 1 || Character.isDigit(tx66.getText().charAt(0))){
            tx66.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx66KeyReleased

    private void tx65KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx65KeyReleased
        if(tx65.getText().length() > 1 || Character.isDigit(tx65.getText().charAt(0))){
            tx65.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx65KeyReleased

    private void tx63KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx63KeyReleased
        if(tx63.getText().length() > 1 || Character.isDigit(tx63.getText().charAt(0))){
            tx63.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx63KeyReleased

    private void tx62KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx62KeyReleased
        if(tx62.getText().length() > 1 || Character.isDigit(tx62.getText().charAt(0))){
            tx62.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx62KeyReleased

    private void tx78KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx78KeyReleased
        if(tx78.getText().length() > 1 || Character.isDigit(tx78.getText().charAt(0))){
            tx78.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx78KeyReleased

    private void tx77KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx77KeyReleased
        if(tx77.getText().length() > 1 || Character.isDigit(tx77.getText().charAt(0))){
            tx77.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx77KeyReleased

    private void tx75KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx75KeyReleased
        if(tx75.getText().length() > 1 || Character.isDigit(tx75.getText().charAt(0))){
            tx75.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx75KeyReleased

    private void tx73KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx73KeyReleased
        if(tx73.getText().length() > 1 || Character.isDigit(tx73.getText().charAt(0))){
            tx73.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx73KeyReleased

    private void tx72KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx72KeyReleased
        if(tx72.getText().length() > 1 || Character.isDigit(tx72.getText().charAt(0))){
            tx72.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx72KeyReleased

    private void tx71KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx71KeyReleased
        if(tx71.getText().length() > 1 || Character.isDigit(tx71.getText().charAt(0))){
            tx71.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx71KeyReleased

    private void tx87KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx87KeyReleased
        if(tx87.getText().length() > 1 || Character.isDigit(tx87.getText().charAt(0))){
            tx87.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx87KeyReleased

    private void tx85KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx85KeyReleased
        if(tx85.getText().length() > 1 || Character.isDigit(tx85.getText().charAt(0))){
            tx85.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx85KeyReleased

    private void tx84KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx84KeyReleased
        if(tx84.getText().length() > 1 || Character.isDigit(tx84.getText().charAt(0))){
            tx84.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx84KeyReleased

    private void tx83KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx83KeyReleased
        if(tx83.getText().length() > 1 || Character.isDigit(tx83.getText().charAt(0))){
            tx83.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx83KeyReleased

    private void tx81KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tx81KeyReleased
        if(tx81.getText().length() > 1 || Character.isDigit(tx81.getText().charAt(0))){
            tx81.setText("");
            Info info = new Info(null, true);
            info.insertarInformacion("Datos erróneos, inserte solamente una letra...");
            info.setVisible(true);
        }
    }//GEN-LAST:event_tx81KeyReleased

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btComprobar;
    private javax.swing.JButton btSolucionar;
    private javax.swing.JButton btVaciar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JProgressBar progressBar;
    private javax.swing.JLabel statusAnimationLabel;
    private javax.swing.JLabel statusMessageLabel;
    private javax.swing.JPanel statusPanel;
    private javax.swing.JTextField tx11;
    private javax.swing.JTextField tx12;
    private javax.swing.JTextField tx13;
    private javax.swing.JTextField tx14;
    private javax.swing.JTextField tx15;
    private javax.swing.JTextField tx16;
    private javax.swing.JTextField tx17;
    private javax.swing.JTextField tx18;
    private javax.swing.JTextField tx21;
    private javax.swing.JTextField tx22;
    private javax.swing.JTextField tx23;
    private javax.swing.JTextField tx24;
    private javax.swing.JTextField tx25;
    private javax.swing.JTextField tx26;
    private javax.swing.JTextField tx27;
    private javax.swing.JTextField tx28;
    private javax.swing.JTextField tx31;
    private javax.swing.JTextField tx32;
    private javax.swing.JTextField tx33;
    private javax.swing.JTextField tx34;
    private javax.swing.JTextField tx35;
    private javax.swing.JTextField tx36;
    private javax.swing.JTextField tx37;
    private javax.swing.JTextField tx38;
    private javax.swing.JTextField tx41;
    private javax.swing.JTextField tx42;
    private javax.swing.JTextField tx43;
    private javax.swing.JTextField tx44;
    private javax.swing.JTextField tx45;
    private javax.swing.JTextField tx46;
    private javax.swing.JTextField tx47;
    private javax.swing.JTextField tx48;
    private javax.swing.JTextField tx51;
    private javax.swing.JTextField tx52;
    private javax.swing.JTextField tx53;
    private javax.swing.JTextField tx54;
    private javax.swing.JTextField tx55;
    private javax.swing.JTextField tx56;
    private javax.swing.JTextField tx57;
    private javax.swing.JTextField tx58;
    private javax.swing.JTextField tx61;
    private javax.swing.JTextField tx62;
    private javax.swing.JTextField tx63;
    private javax.swing.JTextField tx64;
    private javax.swing.JTextField tx65;
    private javax.swing.JTextField tx66;
    private javax.swing.JTextField tx67;
    private javax.swing.JTextField tx68;
    private javax.swing.JTextField tx71;
    private javax.swing.JTextField tx72;
    private javax.swing.JTextField tx73;
    private javax.swing.JTextField tx74;
    private javax.swing.JTextField tx75;
    private javax.swing.JTextField tx76;
    private javax.swing.JTextField tx77;
    private javax.swing.JTextField tx78;
    private javax.swing.JTextField tx81;
    private javax.swing.JTextField tx82;
    private javax.swing.JTextField tx83;
    private javax.swing.JTextField tx84;
    private javax.swing.JTextField tx85;
    private javax.swing.JTextField tx86;
    private javax.swing.JTextField tx87;
    private javax.swing.JTextField tx88;
    // End of variables declaration//GEN-END:variables

    private final Timer messageTimer;
    private final Timer busyIconTimer;
    private final Icon idleIcon;
    private final Icon[] busyIcons = new Icon[15];
    private int busyIconIndex = 0;

    private JDialog aboutBox;
}
