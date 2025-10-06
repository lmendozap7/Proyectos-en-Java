package repartidor;

import java.awt.print.PrinterException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JCheckBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;

/**
 *
 * @author luisma
 */
public class Repartidor extends javax.swing.JFrame implements TableModelListener {

    File ficha = new File("base de datos.csv");
    String[][] matriz = new String[43][19];
    String[] cabeceras = {
        "Productos", "Plan P H", "Real P H", "%", "Plan P G", "Real P G", "%", "Plan T H", "Real T H", "%", "Plan T G", "Real T G", "%", "Plan C H", "Real C H", "%", "Plan C G", "Real C G", "%"
    };

    String[][] leerFichero(File ficha, String[][] matriz) {
        FileInputStream flujo = null;
        try {
            flujo = new FileInputStream(ficha);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Repartidor.class.getName()).log(Level.SEVERE, null, ex);
        }
        Scanner entrada = new Scanner(flujo);
        entrada.nextLine();
        for (int i = 0; i < 43; i++) {
            matriz[i] = entrada.nextLine().split(";");
        }
        return matriz;
    }

    void escribirFichero() {
        FileOutputStream flujoOut = null;
        try {
            flujoOut = new FileOutputStream(ficha);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Repartidor.class.getName()).log(Level.SEVERE, null, ex);
        }
        BufferedWriter salida = new BufferedWriter(new OutputStreamWriter(flujoOut));
        try {
            salida.write(";Plan P H;Real P H;%;Plan P G;Real P G;%;Plan T H;Real T H;%;Plan T G;Real T G;%;Plan C H;Real C H;%;Plan C G;Real C G;%\n");
        } catch (IOException ex) {
            Logger.getLogger(Repartidor.class.getName()).log(Level.SEVERE, null, ex);
        }
        for (int i = 0; i < 43; i++) {
            for (int j = 0; j < 18; j++) {
                try {
                    salida.write(matriz[i][j].concat(";"));
                } catch (IOException ex) {
                    Logger.getLogger(Repartidor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            try {
                salida.write(matriz[i][18].concat("\n"));
            } catch (IOException ex) {
                Logger.getLogger(Repartidor.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        try {
            salida.close();
        } catch (IOException ex) {
            Logger.getLogger(Repartidor.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    boolean esMayorDe9Cifras(JFormattedTextField campo) {
        return campo.getText().length() > 9;
    }

    void calcularPorCiento(JFormattedTextField plan, JFormattedTextField real, JLabel porCiento) {
        double menor = Double.parseDouble(real.getText());
        double mayor = Double.parseDouble(plan.getText());
        double resultado = menor / mayor * 100;
        porCiento.setText(String.format("%.1f", resultado));
    }

    double menorPorCiento(double primero, double segundo, double tercero, double cuarto) {
        double[] arreglo = {primero, segundo, tercero, cuarto};
        Arrays.sort(arreglo);
        return arreglo[0];
    }

    double menorPorCiento(double primero, double segundo, double tercero, double cuarto, double quinto, double sexto) {
        double[] arreglo = {primero, segundo, tercero, cuarto, quinto, sexto};
        Arrays.sort(arreglo);
        return arreglo[0];
    }

    void deshabilitarCampos(JCheckBox chequeo, JLabel texto1, JLabel texto2, JLabel texto3, JLabel texto4, JLabel texto5, JLabel texto6, JLabel texto7, JLabel texto8) {
        if (chequeo.isSelected()) {
            texto1.setEnabled(true);
            texto2.setEnabled(true);
            texto3.setEnabled(true);
            texto4.setEnabled(true);
            texto5.setEnabled(true);
            texto6.setEnabled(true);
            texto7.setEnabled(true);
            texto8.setEnabled(true);
        } else {
            texto1.setEnabled(false);
            texto2.setEnabled(false);
            texto3.setEnabled(false);
            texto4.setEnabled(false);
            texto5.setEnabled(false);
            texto6.setEnabled(false);
            texto7.setEnabled(false);
            texto8.setEnabled(false);
            texto1.setText(null);
            texto2.setText(null);
            texto3.setText(null);
            texto4.setText(null);
            texto5.setText(null);
            texto6.setText(null);
            texto7.setText(null);
            texto8.setText(null);
        }
    }

    void chequeoEdicion(JCheckBox chequeo, JFormattedTextField texto1, JFormattedTextField texto2, JFormattedTextField texto3, JFormattedTextField texto4, JLabel etiqueta1, JLabel etiqueta2) {
        if (chequeo.isSelected()) {
            etiqueta1.setEnabled(true);
            etiqueta2.setEnabled(true);
            texto1.setEnabled(true);
            texto2.setEnabled(true);
            texto3.setEnabled(true);
            texto4.setEnabled(true);

        } else {
            etiqueta1.setEnabled(false);
            etiqueta2.setEnabled(false);
            texto1.setEnabled(false);
            texto2.setEnabled(false);
            texto3.setEnabled(false);
            texto4.setEnabled(false);
            texto1.setText(null);
            texto2.setText(null);
            texto3.setText(null);
            texto4.setText(null);
        }
    }

    /**
     * Creates new form Repartidor
     */
    public Repartidor() {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        marcoTabla = new javax.swing.JFrame();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        imprimir = new javax.swing.JButton();
        guardar = new javax.swing.JButton();
        marcoAcercaDe = new javax.swing.JFrame();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        panelProducto = new javax.swing.JPanel();
        etiquetaCantidad = new javax.swing.JLabel();
        calcular = new javax.swing.JButton();
        reiniciar = new javax.swing.JButton();
        cantidad = new javax.swing.JFormattedTextField();
        etiquetaCodigo = new javax.swing.JLabel();
        actualizar = new javax.swing.JButton();
        insertar = new javax.swing.JButton();
        codigo = new javax.swing.JComboBox();
        mostrarTabla = new javax.swing.JButton();
        tiendas = new javax.swing.JPanel();
        panamHg = new javax.swing.JLabel();
        panamGr = new javax.swing.JLabel();
        trdHg = new javax.swing.JLabel();
        trdGr = new javax.swing.JLabel();
        etiquetaPlan = new javax.swing.JLabel();
        etiquetaReal = new javax.swing.JLabel();
        etiquetaPorCiento = new javax.swing.JLabel();
        etiquetaReparto = new javax.swing.JLabel();
        etiquetaRealFinal = new javax.swing.JLabel();
        etiquetaPorCientoFinal = new javax.swing.JLabel();
        caracolHg = new javax.swing.JLabel();
        caracolGr = new javax.swing.JLabel();
        caracol = new javax.swing.JCheckBox();
        trd = new javax.swing.JCheckBox();
        panamericana = new javax.swing.JCheckBox();
        planPanHG = new javax.swing.JFormattedTextField();
        realPanHG = new javax.swing.JFormattedTextField();
        planPanGR = new javax.swing.JFormattedTextField();
        realPanGR = new javax.swing.JFormattedTextField();
        planTrdHG = new javax.swing.JFormattedTextField();
        realTrdHG = new javax.swing.JFormattedTextField();
        planTrdGR = new javax.swing.JFormattedTextField();
        realTrdGR = new javax.swing.JFormattedTextField();
        planCarHG = new javax.swing.JFormattedTextField();
        realCarHG = new javax.swing.JFormattedTextField();
        planCarGR = new javax.swing.JFormattedTextField();
        realCarGR = new javax.swing.JFormattedTextField();
        porCientoPanHG = new javax.swing.JLabel();
        porCientoPanGR = new javax.swing.JLabel();
        porCientoTrdHG = new javax.swing.JLabel();
        porCientoTrdGR = new javax.swing.JLabel();
        porCientoCarHG = new javax.swing.JLabel();
        porCientoCarGR = new javax.swing.JLabel();
        reparto1 = new javax.swing.JLabel();
        reparto2 = new javax.swing.JLabel();
        reparto3 = new javax.swing.JLabel();
        reparto4 = new javax.swing.JLabel();
        reparto5 = new javax.swing.JLabel();
        reparto6 = new javax.swing.JLabel();
        realFinal1 = new javax.swing.JLabel();
        realFinal2 = new javax.swing.JLabel();
        realFinal3 = new javax.swing.JLabel();
        realFinal4 = new javax.swing.JLabel();
        realFinal5 = new javax.swing.JLabel();
        realFinal6 = new javax.swing.JLabel();
        porCientoFinal1 = new javax.swing.JLabel();
        porCientoFinal2 = new javax.swing.JLabel();
        porCientoFinal3 = new javax.swing.JLabel();
        porCientoFinal4 = new javax.swing.JLabel();
        porCientoFinal5 = new javax.swing.JLabel();
        porCientoFinal6 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        barraMenu = new javax.swing.JMenuBar();
        menuArchivo = new javax.swing.JMenu();
        itemActualizar = new javax.swing.JMenuItem();
        itemCalcular = new javax.swing.JMenuItem();
        insertarDatos = new javax.swing.JMenuItem();
        itemReiniciar = new javax.swing.JMenuItem();
        itemMostrar = new javax.swing.JMenuItem();
        menuAyuda = new javax.swing.JMenu();
        itemAcerca = new javax.swing.JMenuItem();

        marcoTabla.setTitle("Base de Datos");
        marcoTabla.setLocationByPlatform(true);
        marcoTabla.setMinimumSize(new java.awt.Dimension(800, 600));

        tabla.setModel(new javax.swing.table.DefaultTableModel(
            leerFichero(ficha, matriz),
            cabeceras
        )
    );
    jScrollPane1.setViewportView(tabla);
    tabla.getModel().addTableModelListener(this);

    javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
    jPanel1.setLayout(jPanel1Layout);
    jPanel1Layout.setHorizontalGroup(
        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE)
    );
    jPanel1Layout.setVerticalGroup(
        jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 377, Short.MAX_VALUE)
    );

    imprimir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/printer.png"))); // NOI18N
    imprimir.setText("Imprimir");
    imprimir.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            imprimirActionPerformed(evt);
        }
    });

    guardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/salvar.png"))); // NOI18N
    guardar.setText("Guardar");
    guardar.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            guardarActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout marcoTablaLayout = new javax.swing.GroupLayout(marcoTabla.getContentPane());
    marcoTabla.getContentPane().setLayout(marcoTablaLayout);
    marcoTablaLayout.setHorizontalGroup(
        marcoTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(marcoTablaLayout.createSequentialGroup()
            .addGroup(marcoTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, marcoTablaLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(imprimir, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(39, 39, 39)))
            .addContainerGap())
    );

    marcoTablaLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {guardar, imprimir});

    marcoTablaLayout.setVerticalGroup(
        marcoTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(marcoTablaLayout.createSequentialGroup()
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(marcoTablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(guardar)
                .addComponent(imprimir, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap())
    );

    marcoTablaLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {guardar, imprimir});

    marcoAcercaDe.setTitle("Acerca de...");
    marcoAcercaDe.setLocationByPlatform(true);
    marcoAcercaDe.setMinimumSize(new java.awt.Dimension(400, 175));

    jLabel1.setBackground(new java.awt.Color(255, 255, 255));
    jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/avatar.png"))); // NOI18N

    jLabel3.setText("<html>\n<p>Repartidor Holguín - Granma</p>\n<p>Versión 3.0 actualizado con base de datos.</p>\n<p></p>\n<p>Desarrollador:</p>\n<p>Ing. Luis Manuel Mendoza Pérez</p>\n<p>Teléfono: +54035515</p>\n</html>");

    javax.swing.GroupLayout marcoAcercaDeLayout = new javax.swing.GroupLayout(marcoAcercaDe.getContentPane());
    marcoAcercaDe.getContentPane().setLayout(marcoAcercaDeLayout);
    marcoAcercaDeLayout.setHorizontalGroup(
        marcoAcercaDeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(marcoAcercaDeLayout.createSequentialGroup()
            .addComponent(jLabel1)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    marcoAcercaDeLayout.setVerticalGroup(
        marcoAcercaDeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addComponent(jLabel3)
    );

    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
    setTitle("Repartidor Holguín - Granma");
    setLocationByPlatform(true);
    setResizable(false);

    panelProducto.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Producto", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 12))); // NOI18N

    etiquetaCantidad.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    etiquetaCantidad.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    etiquetaCantidad.setText("Cantidad:");

    calcular.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    calcular.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/calculadora.png"))); // NOI18N
    calcular.setMnemonic('c');
    calcular.setText("Calcular");
    calcular.setToolTipText("Repartir la cantidad entrante, se mantienen los porcientos estables");
    calcular.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            calcularActionPerformed(evt);
        }
    });

    reiniciar.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    reiniciar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/clean.png"))); // NOI18N
    reiniciar.setMnemonic('r');
    reiniciar.setText("Reiniciar");
    reiniciar.setToolTipText("Todos los valores serán nulos");
    reiniciar.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            reiniciarActionPerformed(evt);
        }
    });

    cantidad.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));

    etiquetaCodigo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    etiquetaCodigo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    etiquetaCodigo.setText("Nombre:");

    actualizar.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    actualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/up2date.png"))); // NOI18N
    actualizar.setMnemonic('t');
    actualizar.setText("Actualizar");
    actualizar.setToolTipText("Actualizar Plan y Real de acuerdo al Código");
    actualizar.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            actualizarActionPerformed(evt);
        }
    });

    insertar.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    insertar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/salvar.png"))); // NOI18N
    insertar.setMnemonic('i');
    insertar.setText("Insertar");
    insertar.setToolTipText("Insertar valores en la base de datos");
    insertar.setEnabled(false);
    insertar.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            insertarActionPerformed(evt);
        }
    });

    codigo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "ACEITES", "ACONDICIONADORES", "AFTER SHAVE", "BASES P/MAQUILLAJE", "BETUN", "BRILLANTINAS", "CHAMPUES", "CREMA DE PEINAR", "CREMA DENTAL", "CREMA SOLAR", "CREMAS", "CREMAS DE AFEITAR", "CREYONES LABIALES", "DERIZ", "DESODORANTES ROLL - ", "DIP LINER", "ESMALTES", "ESPUMA MOLDEADORA", "ESTUCHE DE REGALOS", "ESTUCHES (COLORETE)", "GEL DE BAÑO", "GEL FIJADOR", "GEL LIMPIADOR", "JABON DE TOCADOR", "JABON HOTEL", "LACA & COLD WAVE", "LAPICES", "MASCARAS", "MINIDOSIS", "PERF. FAMILIAR", "PERF. GRAN CONSUMO", "PERF. SELECTIVA", "PERF. SELECTIVA PUIG", "PEROXIDOS", "POLVO FACIAL", "QUITAESMALTE", "REPARADOR PUNTAS", "REPELENTE", "SOMBRAS", "TALCOS", "TINTES", "TRATAMIENTO INT", "VARIOS" }));

    mostrarTabla.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    mostrarTabla.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/tabla.png"))); // NOI18N
    mostrarTabla.setText("Mostrar Tabla");
    mostrarTabla.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            mostrarTablaActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout panelProductoLayout = new javax.swing.GroupLayout(panelProducto);
    panelProducto.setLayout(panelProductoLayout);
    panelProductoLayout.setHorizontalGroup(
        panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(panelProductoLayout.createSequentialGroup()
            .addGap(50, 50, 50)
            .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(etiquetaCantidad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(etiquetaCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(codigo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cantidad))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(insertar, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(actualizar))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addGroup(panelProductoLayout.createSequentialGroup()
                    .addComponent(reiniciar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(147, 147, 147))
                .addGroup(panelProductoLayout.createSequentialGroup()
                    .addComponent(calcular, javax.swing.GroupLayout.PREFERRED_SIZE, 84, Short.MAX_VALUE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(mostrarTabla)
                    .addContainerGap())))
    );

    panelProductoLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {actualizar, calcular, insertar, reiniciar});

    panelProductoLayout.setVerticalGroup(
        panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(panelProductoLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(panelProductoLayout.createSequentialGroup()
                    .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(actualizar)
                        .addComponent(calcular)
                        .addComponent(mostrarTabla))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(reiniciar)
                        .addComponent(insertar)))
                .addGroup(panelProductoLayout.createSequentialGroup()
                    .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(etiquetaCodigo)
                        .addComponent(codigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(panelProductoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(etiquetaCantidad)
                        .addComponent(cantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(26, 26, 26))))
    );

    tiendas.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Cadenas de tiendas", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 12))); // NOI18N

    panamHg.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    panamHg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    panamHg.setText("Holguín");
    panamHg.setMinimumSize(new java.awt.Dimension(85, 20));
    panamHg.setPreferredSize(new java.awt.Dimension(85, 20));

    panamGr.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    panamGr.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    panamGr.setText("Granma");
    panamGr.setMinimumSize(new java.awt.Dimension(85, 20));
    panamGr.setPreferredSize(new java.awt.Dimension(85, 20));

    trdHg.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    trdHg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    trdHg.setText("Holguín");
    trdHg.setMinimumSize(new java.awt.Dimension(85, 20));
    trdHg.setPreferredSize(new java.awt.Dimension(85, 20));

    trdGr.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    trdGr.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    trdGr.setText("Granma");
    trdGr.setMinimumSize(new java.awt.Dimension(85, 20));
    trdGr.setPreferredSize(new java.awt.Dimension(85, 20));

    etiquetaPlan.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    etiquetaPlan.setText("Plan");
    etiquetaPlan.setMinimumSize(new java.awt.Dimension(85, 20));
    etiquetaPlan.setPreferredSize(new java.awt.Dimension(85, 20));

    etiquetaReal.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    etiquetaReal.setText("Real");
    etiquetaReal.setMinimumSize(new java.awt.Dimension(85, 20));
    etiquetaReal.setPreferredSize(new java.awt.Dimension(85, 20));

    etiquetaPorCiento.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    etiquetaPorCiento.setText("%");
    etiquetaPorCiento.setMinimumSize(new java.awt.Dimension(85, 20));
    etiquetaPorCiento.setPreferredSize(new java.awt.Dimension(85, 20));

    etiquetaReparto.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    etiquetaReparto.setText("Reparto");
    etiquetaReparto.setMinimumSize(new java.awt.Dimension(85, 20));
    etiquetaReparto.setPreferredSize(new java.awt.Dimension(85, 20));

    etiquetaRealFinal.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    etiquetaRealFinal.setText("Real Final");
    etiquetaRealFinal.setMinimumSize(new java.awt.Dimension(85, 20));
    etiquetaRealFinal.setPreferredSize(new java.awt.Dimension(85, 20));

    etiquetaPorCientoFinal.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    etiquetaPorCientoFinal.setText("% Final");
    etiquetaPorCientoFinal.setMinimumSize(new java.awt.Dimension(85, 20));
    etiquetaPorCientoFinal.setPreferredSize(new java.awt.Dimension(85, 20));

    caracolHg.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    caracolHg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    caracolHg.setText("Holguín");
    caracolHg.setMinimumSize(new java.awt.Dimension(85, 20));
    caracolHg.setPreferredSize(new java.awt.Dimension(85, 20));

    caracolGr.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    caracolGr.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    caracolGr.setText("Granma");
    caracolGr.setMinimumSize(new java.awt.Dimension(85, 20));
    caracolGr.setPreferredSize(new java.awt.Dimension(85, 20));

    caracol.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    caracol.setMnemonic('a');
    caracol.setSelected(true);
    caracol.setText("Caracol");
    caracol.setToolTipText("Incluir o excluir cadena de tiendas");
    caracol.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            caracolActionPerformed(evt);
        }
    });

    trd.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    trd.setMnemonic('t');
    trd.setSelected(true);
    trd.setText("TRD");
    trd.setToolTipText("Incluir o excluir cadena de tiendas");
    trd.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            trdActionPerformed(evt);
        }
    });

    panamericana.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    panamericana.setMnemonic('p');
    panamericana.setSelected(true);
    panamericana.setText("Panamericana");
    panamericana.setToolTipText("Incluir o excluir cadena de tiendas");
    panamericana.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            panamericanaActionPerformed(evt);
        }
    });

    planPanHG.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    planPanHG.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    planPanHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    planPanHG.setMinimumSize(new java.awt.Dimension(85, 20));
    planPanHG.setPreferredSize(new java.awt.Dimension(85, 20));

    realPanHG.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    realPanHG.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    realPanHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realPanHG.setMinimumSize(new java.awt.Dimension(85, 20));
    realPanHG.setPreferredSize(new java.awt.Dimension(85, 20));

    planPanGR.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    planPanGR.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    planPanGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    planPanGR.setMinimumSize(new java.awt.Dimension(85, 20));
    planPanGR.setPreferredSize(new java.awt.Dimension(85, 20));

    realPanGR.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    realPanGR.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    realPanGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realPanGR.setMinimumSize(new java.awt.Dimension(85, 20));
    realPanGR.setPreferredSize(new java.awt.Dimension(85, 20));

    planTrdHG.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    planTrdHG.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    planTrdHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    planTrdHG.setMinimumSize(new java.awt.Dimension(85, 20));
    planTrdHG.setPreferredSize(new java.awt.Dimension(85, 20));

    realTrdHG.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    realTrdHG.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    realTrdHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realTrdHG.setMinimumSize(new java.awt.Dimension(85, 20));
    realTrdHG.setPreferredSize(new java.awt.Dimension(85, 20));

    planTrdGR.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    planTrdGR.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    planTrdGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    planTrdGR.setMinimumSize(new java.awt.Dimension(85, 20));
    planTrdGR.setPreferredSize(new java.awt.Dimension(85, 20));

    realTrdGR.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    realTrdGR.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    realTrdGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realTrdGR.setMinimumSize(new java.awt.Dimension(85, 20));
    realTrdGR.setPreferredSize(new java.awt.Dimension(85, 20));

    planCarHG.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    planCarHG.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    planCarHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    planCarHG.setMinimumSize(new java.awt.Dimension(85, 20));
    planCarHG.setPreferredSize(new java.awt.Dimension(85, 20));

    realCarHG.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    realCarHG.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    realCarHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realCarHG.setMinimumSize(new java.awt.Dimension(85, 20));
    realCarHG.setPreferredSize(new java.awt.Dimension(85, 20));

    planCarGR.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    planCarGR.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    planCarGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    planCarGR.setMinimumSize(new java.awt.Dimension(85, 20));
    planCarGR.setPreferredSize(new java.awt.Dimension(85, 20));

    realCarGR.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0"))));
    realCarGR.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
    realCarGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realCarGR.setMinimumSize(new java.awt.Dimension(85, 20));
    realCarGR.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoPanHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoPanHG.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoPanHG.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoPanHG.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoPanHG.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoPanGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoPanGR.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoPanGR.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoPanGR.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoPanGR.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoTrdHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoTrdHG.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoTrdHG.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoTrdHG.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoTrdHG.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoTrdGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoTrdGR.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoTrdGR.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoTrdGR.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoTrdGR.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoCarHG.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoCarHG.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoCarHG.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoCarHG.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoCarHG.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoCarGR.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoCarGR.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoCarGR.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoCarGR.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoCarGR.setPreferredSize(new java.awt.Dimension(85, 20));

    reparto1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    reparto1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    reparto1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    reparto1.setMinimumSize(new java.awt.Dimension(85, 20));
    reparto1.setPreferredSize(new java.awt.Dimension(85, 20));

    reparto2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    reparto2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    reparto2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    reparto2.setMinimumSize(new java.awt.Dimension(85, 20));
    reparto2.setPreferredSize(new java.awt.Dimension(85, 20));

    reparto3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    reparto3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    reparto3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    reparto3.setMinimumSize(new java.awt.Dimension(85, 20));
    reparto3.setPreferredSize(new java.awt.Dimension(85, 20));

    reparto4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    reparto4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    reparto4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    reparto4.setMinimumSize(new java.awt.Dimension(85, 20));
    reparto4.setPreferredSize(new java.awt.Dimension(85, 20));

    reparto5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    reparto5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    reparto5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    reparto5.setMinimumSize(new java.awt.Dimension(85, 20));
    reparto5.setPreferredSize(new java.awt.Dimension(85, 20));

    reparto6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
    reparto6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    reparto6.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    reparto6.setMinimumSize(new java.awt.Dimension(85, 20));
    reparto6.setPreferredSize(new java.awt.Dimension(85, 20));

    realFinal1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realFinal1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    realFinal1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    realFinal1.setMinimumSize(new java.awt.Dimension(85, 20));
    realFinal1.setPreferredSize(new java.awt.Dimension(85, 20));

    realFinal2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realFinal2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    realFinal2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    realFinal2.setMinimumSize(new java.awt.Dimension(85, 20));
    realFinal2.setPreferredSize(new java.awt.Dimension(85, 20));

    realFinal3.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realFinal3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    realFinal3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    realFinal3.setMinimumSize(new java.awt.Dimension(85, 20));
    realFinal3.setPreferredSize(new java.awt.Dimension(85, 20));

    realFinal4.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realFinal4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    realFinal4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    realFinal4.setMinimumSize(new java.awt.Dimension(85, 20));
    realFinal4.setPreferredSize(new java.awt.Dimension(85, 20));

    realFinal5.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realFinal5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    realFinal5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    realFinal5.setMinimumSize(new java.awt.Dimension(85, 20));
    realFinal5.setPreferredSize(new java.awt.Dimension(85, 20));

    realFinal6.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    realFinal6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    realFinal6.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    realFinal6.setMinimumSize(new java.awt.Dimension(85, 20));
    realFinal6.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoFinal1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoFinal1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoFinal1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoFinal1.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoFinal1.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoFinal2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoFinal2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoFinal2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoFinal2.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoFinal2.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoFinal3.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoFinal3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoFinal3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoFinal3.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoFinal3.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoFinal4.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoFinal4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoFinal4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoFinal4.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoFinal4.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoFinal5.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoFinal5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoFinal5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoFinal5.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoFinal5.setPreferredSize(new java.awt.Dimension(85, 20));

    porCientoFinal6.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
    porCientoFinal6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
    porCientoFinal6.setBorder(javax.swing.BorderFactory.createEtchedBorder());
    porCientoFinal6.setMinimumSize(new java.awt.Dimension(85, 20));
    porCientoFinal6.setPreferredSize(new java.awt.Dimension(85, 20));

    jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

    javax.swing.GroupLayout tiendasLayout = new javax.swing.GroupLayout(tiendas);
    tiendas.setLayout(tiendasLayout);
    tiendasLayout.setHorizontalGroup(
        tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(tiendasLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(tiendasLayout.createSequentialGroup()
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(etiquetaReal, javax.swing.GroupLayout.PREFERRED_SIZE, 57, Short.MAX_VALUE)
                        .addComponent(etiquetaPorCiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(etiquetaPlan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(panamHg, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 98, Short.MAX_VALUE)
                        .addComponent(planPanHG, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(realPanHG, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(porCientoPanHG, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(realPanGR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(planPanGR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(panamGr, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(porCientoPanGR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(tiendasLayout.createSequentialGroup()
                            .addComponent(trdHg, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(trdGr, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(caracolHg, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(caracolGr, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(tiendasLayout.createSequentialGroup()
                            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(realTrdHG, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(planTrdHG, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(porCientoTrdHG, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(planTrdGR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(realTrdGR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(porCientoTrdGR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(planCarHG, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(realCarHG, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(porCientoCarHG, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(planCarGR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(realCarGR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(porCientoCarGR, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(tiendasLayout.createSequentialGroup()
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(etiquetaPorCientoFinal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(etiquetaRealFinal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(etiquetaReparto, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(tiendasLayout.createSequentialGroup()
                            .addComponent(reparto1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(reparto2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(tiendasLayout.createSequentialGroup()
                            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(realFinal1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(porCientoFinal1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(porCientoFinal2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(realFinal2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(reparto3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(realFinal3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(porCientoFinal3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(reparto4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(realFinal4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(porCientoFinal4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(reparto5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(realFinal5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(porCientoFinal5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(reparto6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(realFinal6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(porCientoFinal6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE))
                .addGroup(tiendasLayout.createSequentialGroup()
                    .addGap(170, 170, 170)
                    .addComponent(panamericana)
                    .addGap(142, 142, 142)
                    .addComponent(trd)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(caracol)
                    .addGap(84, 84, 84))))
        .addGroup(tiendasLayout.createSequentialGroup()
            .addComponent(jSeparator1)
            .addContainerGap())
    );

    tiendasLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {caracolGr, caracolHg, etiquetaPlan, etiquetaPorCiento, etiquetaPorCientoFinal, etiquetaReal, etiquetaRealFinal, etiquetaReparto, panamGr, panamHg, planCarGR, planCarHG, planPanGR, planPanHG, planTrdGR, planTrdHG, porCientoCarGR, porCientoCarHG, porCientoFinal1, porCientoFinal2, porCientoFinal3, porCientoFinal4, porCientoFinal5, porCientoFinal6, porCientoPanGR, porCientoPanHG, porCientoTrdGR, porCientoTrdHG, realCarGR, realCarHG, realFinal1, realFinal2, realFinal3, realFinal4, realFinal5, realFinal6, realPanGR, realPanHG, realTrdGR, realTrdHG, reparto1, reparto2, reparto3, reparto4, reparto5, reparto6, trdGr, trdHg});

    tiendasLayout.setVerticalGroup(
        tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(tiendasLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(caracol)
                .addComponent(trd)
                .addComponent(panamericana))
            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(tiendasLayout.createSequentialGroup()
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(trdHg, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(trdGr, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(caracolHg, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(caracolGr, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(planTrdHG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(planTrdGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(planCarHG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(planCarGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(realTrdHG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(realTrdGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(realCarHG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(realCarGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(11, 11, 11))
                .addGroup(tiendasLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(etiquetaPlan, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(tiendasLayout.createSequentialGroup()
                            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(panamHg, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(panamGr, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(12, 12, 12)
                            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(planPanHG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(planPanGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGap(12, 12, 12)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(realPanHG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(etiquetaReal, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(realPanGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(porCientoCarHG, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(porCientoPanGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(porCientoTrdGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(etiquetaPorCiento, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(porCientoTrdHG, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(porCientoPanHG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(porCientoCarGR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGap(11, 11, 11)
            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(17, 17, 17)
            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(reparto1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(reparto2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(etiquetaReparto, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(reparto4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(reparto6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(reparto3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(reparto5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(realFinal2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(realFinal1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addComponent(etiquetaRealFinal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(realFinal6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(realFinal5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(realFinal4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(realFinal3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(tiendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(porCientoFinal5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(porCientoFinal4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(porCientoFinal3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(porCientoFinal6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tiendasLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(etiquetaPorCientoFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(porCientoFinal2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(porCientoFinal1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap())
    );

    tiendasLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {caracolGr, caracolHg, etiquetaPlan, etiquetaPorCiento, etiquetaPorCientoFinal, etiquetaReal, etiquetaRealFinal, etiquetaReparto, panamGr, panamHg, planCarGR, planCarHG, planPanGR, planPanHG, planTrdGR, planTrdHG, porCientoCarGR, porCientoCarHG, porCientoFinal1, porCientoFinal2, porCientoFinal3, porCientoFinal4, porCientoFinal5, porCientoFinal6, porCientoPanGR, porCientoPanHG, porCientoTrdGR, porCientoTrdHG, realCarGR, realCarHG, realFinal1, realFinal2, realFinal3, realFinal4, realFinal5, realFinal6, realPanGR, realPanHG, realTrdGR, realTrdHG, reparto1, reparto2, reparto3, reparto4, reparto5, reparto6, trdGr, trdHg});

    menuArchivo.setText("Acciones");

    itemActualizar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F5, 0));
    itemActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/up2date.png"))); // NOI18N
    itemActualizar.setText("Actualizar");
    itemActualizar.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            itemActualizarActionPerformed(evt);
        }
    });
    menuArchivo.add(itemActualizar);

    itemCalcular.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F6, 0));
    itemCalcular.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/calculadora.png"))); // NOI18N
    itemCalcular.setText("Calcular");
    itemCalcular.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            itemCalcularActionPerformed(evt);
        }
    });
    menuArchivo.add(itemCalcular);

    insertarDatos.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F7, 0));
    insertarDatos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/salvar.png"))); // NOI18N
    insertarDatos.setText("Insertar");
    insertarDatos.setEnabled(false);
    insertarDatos.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            insertarDatosActionPerformed(evt);
        }
    });
    menuArchivo.add(insertarDatos);

    itemReiniciar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F8, 0));
    itemReiniciar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/clean.png"))); // NOI18N
    itemReiniciar.setText("Reiniciar");
    itemReiniciar.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            itemReiniciarActionPerformed(evt);
        }
    });
    menuArchivo.add(itemReiniciar);

    itemMostrar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F9, 0));
    itemMostrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/tabla.png"))); // NOI18N
    itemMostrar.setText("Mostrar Tabla");
    menuArchivo.add(itemMostrar);

    barraMenu.add(menuArchivo);

    menuAyuda.setText("Ayuda");

    itemAcerca.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F2, 0));
    itemAcerca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fotos/acercaDe.png"))); // NOI18N
    itemAcerca.setText("Acerca de...");
    itemAcerca.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            itemAcercaActionPerformed(evt);
        }
    });
    menuAyuda.add(itemAcerca);

    barraMenu.add(menuAyuda);

    setJMenuBar(barraMenu);

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(panelProducto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(tiendas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addComponent(panelProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(tiendas, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void panamericanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_panamericanaActionPerformed
        chequeoEdicion(panamericana, realPanHG, planPanHG, realPanGR, planPanGR, panamHg, panamGr);
        deshabilitarCampos(panamericana, porCientoPanHG, porCientoPanGR, reparto1, reparto2, realFinal1, realFinal2, porCientoFinal1, porCientoFinal2);

    }//GEN-LAST:event_panamericanaActionPerformed

    private void trdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_trdActionPerformed
        chequeoEdicion(trd, realTrdHG, planTrdHG, realTrdGR, planTrdGR, trdHg, trdGr);
        deshabilitarCampos(trd, porCientoTrdHG, porCientoTrdGR, reparto3, reparto4, realFinal3, realFinal4, porCientoFinal3, porCientoFinal4);
    }//GEN-LAST:event_trdActionPerformed

    private void caracolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_caracolActionPerformed
        chequeoEdicion(caracol, realCarHG, planCarHG, realCarGR, planCarGR, caracolHg, caracolGr);
        deshabilitarCampos(caracol, porCientoCarHG, porCientoCarGR, reparto5, reparto6, realFinal5, realFinal6, porCientoFinal5, porCientoFinal6);
    }//GEN-LAST:event_caracolActionPerformed

    private void insertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertarActionPerformed
        int n = JOptionPane.showConfirmDialog(rootPane, "¿Estás seguro(a) de que quieres insertar los datos?", "Pregunta", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (n == JOptionPane.OK_OPTION) {
            insertar.setEnabled(false);
            insertarDatos.setEnabled(false);
            leerFichero(ficha, matriz);
            if (panamericana.isSelected()) {
                matriz[codigo.getSelectedIndex()][1] = planPanHG.getText();
                matriz[codigo.getSelectedIndex()][4] = planPanGR.getText();
                matriz[codigo.getSelectedIndex()][2] = realFinal1.getText();
                matriz[codigo.getSelectedIndex()][5] = realFinal2.getText();
                matriz[codigo.getSelectedIndex()][3] = porCientoFinal1.getText().concat("%");
                matriz[codigo.getSelectedIndex()][6] = porCientoFinal2.getText().concat("%");
            }
            if (trd.isSelected()) {
                matriz[codigo.getSelectedIndex()][7] = planTrdHG.getText();
                matriz[codigo.getSelectedIndex()][10] = planTrdGR.getText();
                matriz[codigo.getSelectedIndex()][8] = realFinal3.getText();
                matriz[codigo.getSelectedIndex()][11] = realFinal4.getText();
                matriz[codigo.getSelectedIndex()][9] = porCientoFinal3.getText().concat("%");
                matriz[codigo.getSelectedIndex()][12] = porCientoFinal4.getText().concat("%");
            }
            if (caracol.isSelected()) {
                matriz[codigo.getSelectedIndex()][13] = planCarHG.getText();
                matriz[codigo.getSelectedIndex()][16] = planCarGR.getText();
                matriz[codigo.getSelectedIndex()][14] = realFinal5.getText();
                matriz[codigo.getSelectedIndex()][17] = realFinal6.getText();
                matriz[codigo.getSelectedIndex()][15] = porCientoFinal5.getText().concat("%");
                matriz[codigo.getSelectedIndex()][18] = porCientoFinal6.getText().concat("%");
            }
            escribirFichero();
            JOptionPane.showMessageDialog(rootPane, "Los valores fueron insertados correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(rootPane, "Los valores no fueron insertados en la base de datos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_insertarActionPerformed

    private void actualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualizarActionPerformed
        leerFichero(ficha, matriz);
        int valor = codigo.getSelectedIndex();
        if (panamericana.isSelected()) {
            planPanHG.setText(matriz[valor][1]);
            realPanHG.setText(matriz[valor][2]);

            planPanGR.setText(matriz[valor][4]);
            realPanGR.setText(matriz[valor][5]);
        }

        if (trd.isSelected()) {
            planTrdHG.setText(matriz[valor][7]);
            realTrdHG.setText(matriz[valor][8]);

            planTrdGR.setText(matriz[valor][10]);
            realTrdGR.setText(matriz[valor][11]);
        }

        if (caracol.isSelected()) {
            planCarHG.setText(matriz[valor][13]);
            realCarHG.setText(matriz[valor][14]);

            planCarGR.setText(matriz[valor][16]);
            realCarGR.setText(matriz[valor][17]);
        }
        cantidad.setText(null);
        porCientoPanHG.setText(null);
        porCientoPanGR.setText(null);
        porCientoTrdHG.setText(null);
        porCientoTrdGR.setText(null);
        porCientoCarHG.setText(null);
        porCientoCarGR.setText(null);
        reparto1.setText(null);
        reparto2.setText(null);
        reparto3.setText(null);
        reparto4.setText(null);
        reparto5.setText(null);
        reparto6.setText(null);
        realFinal1.setText(null);
        realFinal2.setText(null);
        realFinal3.setText(null);
        realFinal4.setText(null);
        realFinal5.setText(null);
        realFinal6.setText(null);
        porCientoFinal1.setText(null);
        porCientoFinal2.setText(null);
        porCientoFinal3.setText(null);
        porCientoFinal4.setText(null);
        porCientoFinal5.setText(null);
        porCientoFinal6.setText(null);
    }//GEN-LAST:event_actualizarActionPerformed

    private void reiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reiniciarActionPerformed
        cantidad.setText(null);
        planPanHG.setText(null);
        planPanGR.setText(null);
        planTrdHG.setText(null);
        planTrdGR.setText(null);
        planCarHG.setText(null);
        planCarGR.setText(null);
        realPanHG.setText(null);
        realPanGR.setText(null);
        realTrdHG.setText(null);
        realTrdGR.setText(null);
        realCarHG.setText(null);
        realCarGR.setText(null);
        porCientoPanHG.setText(null);
        porCientoPanGR.setText(null);
        porCientoTrdHG.setText(null);
        porCientoTrdGR.setText(null);
        porCientoCarHG.setText(null);
        porCientoCarGR.setText(null);
        reparto1.setText(null);
        reparto2.setText(null);
        reparto3.setText(null);
        reparto4.setText(null);
        reparto5.setText(null);
        reparto6.setText(null);
        realFinal1.setText(null);
        realFinal2.setText(null);
        realFinal3.setText(null);
        realFinal4.setText(null);
        realFinal5.setText(null);
        realFinal6.setText(null);
        porCientoFinal1.setText(null);
        porCientoFinal2.setText(null);
        porCientoFinal3.setText(null);
        porCientoFinal4.setText(null);
        porCientoFinal5.setText(null);
        porCientoFinal6.setText(null);
        insertar.setEnabled(false);
        insertarDatos.setEnabled(false);

    }//GEN-LAST:event_reiniciarActionPerformed

    private void calcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calcularActionPerformed
        if (panamericana.isSelected() && trd.isSelected() && caracol.isSelected()) {
            if (!cantidad.getText().isEmpty() && !planCarHG.getText().isEmpty() && !planTrdGR.getText().isEmpty() && !planTrdHG.getText().isEmpty() && !planCarGR.getText().isEmpty() && !planPanHG.getText().isEmpty() && !planPanGR.getText().isEmpty() && !realCarHG.getText().isEmpty() && !realCarGR.getText().isEmpty() && !realPanHG.getText().isEmpty() && !realTrdGR.getText().isEmpty() && !realTrdHG.getText().isEmpty() && !realPanGR.getText().isEmpty()) {
                if (esMayorDe9Cifras(cantidad) || esMayorDe9Cifras(planPanHG) || esMayorDe9Cifras(planPanGR) || esMayorDe9Cifras(planTrdHG) || esMayorDe9Cifras(planTrdGR) || esMayorDe9Cifras(planCarHG) || esMayorDe9Cifras(planCarGR) || esMayorDe9Cifras(realPanHG) || esMayorDe9Cifras(realPanGR) || esMayorDe9Cifras(realTrdHG) || esMayorDe9Cifras(realTrdGR) || esMayorDe9Cifras(realCarHG) || esMayorDe9Cifras(realCarGR)) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores no deben superar las 9 cifras.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else if ("0".equals(planPanHG.getText()) || "0".equals(planPanGR.getText()) || "0".equals(planTrdHG.getText()) || "0".equals(planTrdGR.getText()) || "0".equals(planCarHG.getText()) || "0".equals(planCarGR.getText())) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores del plan no deben ser 0.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    calcularPorCiento(planPanHG, realPanHG, porCientoPanHG);
                    calcularPorCiento(planPanGR, realPanGR, porCientoPanGR);
                    calcularPorCiento(planTrdHG, realTrdHG, porCientoTrdHG);
                    calcularPorCiento(planTrdGR, realTrdGR, porCientoTrdGR);
                    calcularPorCiento(planCarHG, realCarHG, porCientoCarHG);
                    calcularPorCiento(planCarGR, realCarGR, porCientoCarGR);
                    int contador = Integer.parseInt(cantidad.getText());
                    double porCientoTemp1 = Double.parseDouble(realPanHG.getText()) / Double.parseDouble(planPanHG.getText()) * 100;
                    double porCientoTemp2 = Double.parseDouble(realPanGR.getText()) / Double.parseDouble(planPanGR.getText()) * 100;
                    double porCientoTemp3 = Double.parseDouble(realTrdHG.getText()) / Double.parseDouble(planTrdHG.getText()) * 100;
                    double porCientoTemp4 = Double.parseDouble(realTrdGR.getText()) / Double.parseDouble(planTrdGR.getText()) * 100;
                    double porCientoTemp5 = Double.parseDouble(realCarHG.getText()) / Double.parseDouble(planCarHG.getText()) * 100;
                    double porCientoTemp6 = Double.parseDouble(realCarGR.getText()) / Double.parseDouble(planCarGR.getText()) * 100;
                    int realTemp1 = 0, realTemp2 = 0, realTemp3 = 0, realTemp4 = 0, realTemp5 = 0, realTemp6 = 0;
                    double temporal1 = Double.parseDouble(realPanHG.getText());
                    double temporal2 = Double.parseDouble(realPanGR.getText());
                    double temporal3 = Double.parseDouble(realTrdHG.getText());
                    double temporal4 = Double.parseDouble(realTrdGR.getText());
                    double temporal5 = Double.parseDouble(realCarHG.getText());
                    double temporal6 = Double.parseDouble(realCarGR.getText());
                    while (contador > 0) {
                        if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp3, porCientoTemp4, porCientoTemp5, porCientoTemp6) == porCientoTemp1) {
                            realTemp1++;
                            temporal1++;
                            porCientoTemp1 = (temporal1) / Double.parseDouble(planPanHG.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp3, porCientoTemp4, porCientoTemp5, porCientoTemp6) == porCientoTemp2) {
                            realTemp2++;
                            temporal2++;
                            porCientoTemp2 = (temporal2) / Double.parseDouble(planPanGR.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp3, porCientoTemp4, porCientoTemp5, porCientoTemp6) == porCientoTemp3) {
                            realTemp3++;
                            temporal3++;
                            porCientoTemp3 = (temporal3) / Double.parseDouble(planTrdHG.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp3, porCientoTemp4, porCientoTemp5, porCientoTemp6) == porCientoTemp4) {
                            realTemp4++;
                            temporal4++;
                            porCientoTemp4 = (temporal4) / Double.parseDouble(planTrdGR.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp3, porCientoTemp4, porCientoTemp5, porCientoTemp6) == porCientoTemp5) {
                            realTemp5++;
                            temporal5++;
                            porCientoTemp5 = (temporal5) / Double.parseDouble(planCarHG.getText()) * 100;
                            contador--;
                        } else {
                            realTemp6++;
                            temporal6++;
                            porCientoTemp6 = (temporal6) / Double.parseDouble(planCarGR.getText()) * 100;
                            contador--;
                        }
                    }
                    reparto1.setText(String.valueOf(realTemp1));
                    reparto2.setText(String.valueOf(realTemp2));
                    reparto3.setText(String.valueOf(realTemp3));
                    reparto4.setText(String.valueOf(realTemp4));
                    reparto5.setText(String.valueOf(realTemp5));
                    reparto6.setText(String.valueOf(realTemp6));
                    porCientoFinal1.setText(String.format("%.1f", porCientoTemp1));
                    porCientoFinal2.setText(String.format("%.1f", porCientoTemp2));
                    porCientoFinal3.setText(String.format("%.1f", porCientoTemp3));
                    porCientoFinal4.setText(String.format("%.1f", porCientoTemp4));
                    porCientoFinal5.setText(String.format("%.1f", porCientoTemp5));
                    porCientoFinal6.setText(String.format("%.1f", porCientoTemp6));
                    realFinal1.setText(String.valueOf(realTemp1 + Integer.parseInt(realPanHG.getText())));
                    realFinal2.setText(String.valueOf(realTemp2 + Integer.parseInt(realPanGR.getText())));
                    realFinal3.setText(String.valueOf(realTemp3 + Integer.parseInt(realTrdHG.getText())));
                    realFinal4.setText(String.valueOf(realTemp4 + Integer.parseInt(realTrdGR.getText())));
                    realFinal5.setText(String.valueOf(realTemp5 + Integer.parseInt(realCarHG.getText())));
                    realFinal6.setText(String.valueOf(realTemp6 + Integer.parseInt(realCarGR.getText())));
                    insertar.setEnabled(true);
                    insertarDatos.setEnabled(true);
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Aún existen campos vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else if (panamericana.isSelected() && trd.isSelected()) {
            if (!cantidad.getText().isEmpty() && !planPanHG.getText().isEmpty() && !planPanGR.getText().isEmpty() && !planTrdHG.getText().isEmpty() && !planTrdGR.getText().isEmpty() && !realPanHG.getText().isEmpty() && !realPanGR.getText().isEmpty() && !realTrdHG.getText().isEmpty() && !realTrdGR.getText().isEmpty()) {
                if (esMayorDe9Cifras(cantidad) || esMayorDe9Cifras(planPanHG) || esMayorDe9Cifras(planPanGR) || esMayorDe9Cifras(planTrdHG) || esMayorDe9Cifras(planTrdGR) || esMayorDe9Cifras(realPanHG) || esMayorDe9Cifras(realPanGR) || esMayorDe9Cifras(realTrdHG) || esMayorDe9Cifras(realTrdGR)) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores no deben superar las 9 cifras.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else if ("0".equals(planPanHG.getText()) || "0".equals(planPanGR.getText()) || "0".equals(planTrdHG.getText()) || "0".equals(planTrdGR.getText())) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores del plan no deben ser 0.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    calcularPorCiento(planPanHG, realPanHG, porCientoPanHG);
                    calcularPorCiento(planPanGR, realPanGR, porCientoPanGR);
                    calcularPorCiento(planTrdHG, realTrdHG, porCientoTrdHG);
                    calcularPorCiento(planTrdGR, realTrdGR, porCientoTrdGR);
                    int contador = Integer.parseInt(cantidad.getText());
                    double porCientoTemp1 = Double.parseDouble(realPanHG.getText()) / Double.parseDouble(planPanHG.getText()) * 100;
                    double porCientoTemp2 = Double.parseDouble(realPanGR.getText()) / Double.parseDouble(planPanGR.getText()) * 100;
                    double porCientoTemp3 = Double.parseDouble(realTrdHG.getText()) / Double.parseDouble(planTrdHG.getText()) * 100;
                    double porCientoTemp4 = Double.parseDouble(realTrdGR.getText()) / Double.parseDouble(planTrdGR.getText()) * 100;
                    int realTemp1 = 0, realTemp2 = 0, realTemp3 = 0, realTemp4 = 0;
                    double temporal1 = Double.parseDouble(realPanHG.getText());
                    double temporal2 = Double.parseDouble(realPanGR.getText());
                    double temporal3 = Double.parseDouble(realTrdHG.getText());
                    double temporal4 = Double.parseDouble(realTrdGR.getText());
                    while (contador > 0) {
                        if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp3, porCientoTemp4) == porCientoTemp1) {
                            realTemp1++;
                            temporal1++;
                            porCientoTemp1 = (temporal1) / Double.parseDouble(planPanHG.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp3, porCientoTemp4) == porCientoTemp2) {
                            realTemp2++;
                            temporal2++;
                            porCientoTemp2 = (temporal2) / Double.parseDouble(planPanGR.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp3, porCientoTemp4) == porCientoTemp3) {
                            realTemp3++;
                            temporal3++;
                            porCientoTemp3 = (temporal3) / Double.parseDouble(planTrdHG.getText()) * 100;
                            contador--;
                        } else {
                            realTemp4++;
                            temporal4++;
                            porCientoTemp4 = (temporal4) / Double.parseDouble(planTrdGR.getText()) * 100;
                            contador--;
                        }
                    }
                    reparto1.setText(String.valueOf(realTemp1));
                    reparto2.setText(String.valueOf(realTemp2));
                    reparto3.setText(String.valueOf(realTemp3));
                    reparto4.setText(String.valueOf(realTemp4));
                    porCientoFinal1.setText(String.format("%.1f", porCientoTemp1));
                    porCientoFinal2.setText(String.format("%.1f", porCientoTemp2));
                    porCientoFinal3.setText(String.format("%.1f", porCientoTemp3));
                    porCientoFinal4.setText(String.format("%.1f", porCientoTemp4));
                    realFinal1.setText(String.valueOf(realTemp1 + Integer.parseInt(realPanHG.getText())));
                    realFinal2.setText(String.valueOf(realTemp2 + Integer.parseInt(realPanGR.getText())));
                    realFinal3.setText(String.valueOf(realTemp3 + Integer.parseInt(realTrdHG.getText())));
                    realFinal4.setText(String.valueOf(realTemp4 + Integer.parseInt(realTrdGR.getText())));
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Aún existen campos vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
            insertar.setEnabled(true);
            insertarDatos.setEnabled(true);
        } else if (trd.isSelected() && caracol.isSelected()) {
            if (!cantidad.getText().isEmpty() && !planCarHG.getText().isEmpty() && !planCarGR.getText().isEmpty() && !planTrdHG.getText().isEmpty() && !planTrdGR.getText().isEmpty() && !realCarHG.getText().isEmpty() && !realCarGR.getText().isEmpty() && !realTrdHG.getText().isEmpty() && !realTrdGR.getText().isEmpty()) {
                if (esMayorDe9Cifras(cantidad) || esMayorDe9Cifras(planTrdHG) || esMayorDe9Cifras(planTrdGR) || esMayorDe9Cifras(planCarHG) || esMayorDe9Cifras(planCarGR) || esMayorDe9Cifras(realTrdHG) || esMayorDe9Cifras(realTrdGR) || esMayorDe9Cifras(realCarHG) || esMayorDe9Cifras(realCarGR)) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores no deben superar las 9 cifras.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else if ("0".equals(planCarHG.getText()) || "0".equals(planCarGR.getText()) || "0".equals(planTrdHG.getText()) || "0".equals(planTrdGR.getText())) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores del plan no deben ser 0.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    calcularPorCiento(planTrdHG, realTrdHG, porCientoTrdHG);
                    calcularPorCiento(planTrdGR, realTrdGR, porCientoTrdGR);
                    calcularPorCiento(planCarHG, realCarHG, porCientoCarHG);
                    calcularPorCiento(planCarGR, realCarGR, porCientoCarGR);
                    int contador = Integer.parseInt(cantidad.getText());
                    double porCientoTemp3 = Double.parseDouble(realTrdHG.getText()) / Double.parseDouble(planTrdHG.getText()) * 100;
                    double porCientoTemp4 = Double.parseDouble(realTrdGR.getText()) / Double.parseDouble(planTrdGR.getText()) * 100;
                    double porCientoTemp5 = Double.parseDouble(realCarHG.getText()) / Double.parseDouble(planCarHG.getText()) * 100;
                    double porCientoTemp6 = Double.parseDouble(realCarGR.getText()) / Double.parseDouble(planCarGR.getText()) * 100;
                    int realTemp3 = 0, realTemp4 = 0, realTemp5 = 0, realTemp6 = 0;
                    double temporal3 = Double.parseDouble(realTrdHG.getText());
                    double temporal4 = Double.parseDouble(realTrdGR.getText());
                    double temporal5 = Double.parseDouble(realCarHG.getText());
                    double temporal6 = Double.parseDouble(realCarGR.getText());
                    while (contador > 0) {
                        if (menorPorCiento(porCientoTemp3, porCientoTemp4, porCientoTemp5, porCientoTemp6) == porCientoTemp3) {
                            realTemp3++;
                            temporal3++;
                            porCientoTemp3 = (temporal3) / Double.parseDouble(planTrdHG.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp3, porCientoTemp4, porCientoTemp5, porCientoTemp6) == porCientoTemp4) {
                            realTemp4++;
                            temporal4++;
                            porCientoTemp4 = (temporal4) / Double.parseDouble(planTrdGR.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp3, porCientoTemp4, porCientoTemp5, porCientoTemp6) == porCientoTemp5) {
                            realTemp5++;
                            temporal5++;
                            porCientoTemp5 = (temporal5) / Double.parseDouble(planCarHG.getText()) * 100;
                            contador--;
                        } else {
                            realTemp6++;
                            temporal6++;
                            porCientoTemp6 = (temporal6) / Double.parseDouble(planCarGR.getText()) * 100;
                            contador--;
                        }
                    }
                    reparto3.setText(String.valueOf(realTemp3));
                    reparto4.setText(String.valueOf(realTemp4));
                    reparto5.setText(String.valueOf(realTemp5));
                    reparto6.setText(String.valueOf(realTemp6));
                    porCientoFinal3.setText(String.format("%.1f", porCientoTemp3));
                    porCientoFinal4.setText(String.format("%.1f", porCientoTemp4));
                    porCientoFinal5.setText(String.format("%.1f", porCientoTemp5));
                    porCientoFinal6.setText(String.format("%.1f", porCientoTemp6));
                    realFinal3.setText(String.valueOf(realTemp3 + Integer.parseInt(realTrdHG.getText())));
                    realFinal4.setText(String.valueOf(realTemp4 + Integer.parseInt(realTrdGR.getText())));
                    realFinal5.setText(String.valueOf(realTemp5 + Integer.parseInt(realCarHG.getText())));
                    realFinal6.setText(String.valueOf(realTemp6 + Integer.parseInt(realCarGR.getText())));
                    insertar.setEnabled(true);
                    insertarDatos.setEnabled(true);
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Aún existen campos vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }

        } else if (panamericana.isSelected() && caracol.isSelected()) {
            if (!cantidad.getText().isEmpty() && !planCarHG.getText().isEmpty() && !planCarGR.getText().isEmpty() && !planPanHG.getText().isEmpty() && !planPanGR.getText().isEmpty() && !realCarHG.getText().isEmpty() && !realCarGR.getText().isEmpty() && !realPanHG.getText().isEmpty() && !realPanGR.getText().isEmpty()) {
                if (esMayorDe9Cifras(cantidad) || esMayorDe9Cifras(planPanHG) || esMayorDe9Cifras(planPanGR) || esMayorDe9Cifras(planCarHG) || esMayorDe9Cifras(planCarGR) || esMayorDe9Cifras(realPanHG) || esMayorDe9Cifras(realPanGR) || esMayorDe9Cifras(realCarHG) || esMayorDe9Cifras(realCarGR)) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores no deben superar las 9 cifras.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else if ("0".equals(planPanHG.getText()) || "0".equals(planPanGR.getText()) || "0".equals(planCarHG.getText()) || "0".equals(planCarGR.getText())) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores del plan no deben ser 0.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    calcularPorCiento(planPanHG, realPanHG, porCientoPanHG);
                    calcularPorCiento(planPanGR, realPanGR, porCientoPanGR);
                    calcularPorCiento(planCarHG, realCarHG, porCientoCarHG);
                    calcularPorCiento(planCarGR, realCarGR, porCientoCarGR);
                    int contador = Integer.parseInt(cantidad.getText());
                    double porCientoTemp1 = Double.parseDouble(realPanHG.getText()) / Double.parseDouble(planPanHG.getText()) * 100;
                    double porCientoTemp2 = Double.parseDouble(realPanGR.getText()) / Double.parseDouble(planPanGR.getText()) * 100;
                    double porCientoTemp5 = Double.parseDouble(realCarHG.getText()) / Double.parseDouble(planCarHG.getText()) * 100;
                    double porCientoTemp6 = Double.parseDouble(realCarGR.getText()) / Double.parseDouble(planCarGR.getText()) * 100;
                    int realTemp1 = 0, realTemp2 = 0, realTemp5 = 0, realTemp6 = 0;
                    double temporal1 = Double.parseDouble(realPanHG.getText());
                    double temporal2 = Double.parseDouble(realPanGR.getText());
                    double temporal5 = Double.parseDouble(realCarHG.getText());
                    double temporal6 = Double.parseDouble(realCarGR.getText());
                    while (contador > 0) {
                        if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp5, porCientoTemp6) == porCientoTemp1) {
                            realTemp1++;
                            temporal1++;
                            porCientoTemp1 = (temporal1) / Double.parseDouble(planPanHG.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp5, porCientoTemp6) == porCientoTemp2) {
                            realTemp2++;
                            temporal2++;
                            porCientoTemp2 = (temporal2) / Double.parseDouble(planPanGR.getText()) * 100;
                            contador--;
                        } else if (menorPorCiento(porCientoTemp1, porCientoTemp2, porCientoTemp5, porCientoTemp6) == porCientoTemp5) {
                            realTemp5++;
                            temporal5++;
                            porCientoTemp5 = (temporal5) / Double.parseDouble(planCarHG.getText()) * 100;
                            contador--;
                        } else {
                            realTemp6++;
                            temporal6++;
                            porCientoTemp6 = (temporal6) / Double.parseDouble(planCarGR.getText()) * 100;
                            contador--;
                        }
                    }
                    reparto1.setText(String.valueOf(realTemp1));
                    reparto2.setText(String.valueOf(realTemp2));
                    reparto5.setText(String.valueOf(realTemp5));
                    reparto6.setText(String.valueOf(realTemp6));
                    porCientoFinal1.setText(String.format("%.1f", porCientoTemp1));
                    porCientoFinal2.setText(String.format("%.1f", porCientoTemp2));
                    porCientoFinal5.setText(String.format("%.1f", porCientoTemp5));
                    porCientoFinal6.setText(String.format("%.1f", porCientoTemp6));
                    realFinal1.setText(String.valueOf(realTemp1 + Integer.parseInt(realPanHG.getText())));
                    realFinal2.setText(String.valueOf(realTemp2 + Integer.parseInt(realPanGR.getText())));
                    realFinal5.setText(String.valueOf(realTemp5 + Integer.parseInt(realCarHG.getText())));
                    realFinal6.setText(String.valueOf(realTemp6 + Integer.parseInt(realCarGR.getText())));
                    insertar.setEnabled(true);
                    insertarDatos.setEnabled(true);
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Aún existen campos vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else if (panamericana.isSelected()) {
            if (!cantidad.getText().isEmpty() && !planPanHG.getText().isEmpty() && !planPanGR.getText().isEmpty() && !realPanHG.getText().isEmpty() && !realPanGR.getText().isEmpty()) {
                if (esMayorDe9Cifras(cantidad) || esMayorDe9Cifras(planPanHG) || esMayorDe9Cifras(planPanGR) || esMayorDe9Cifras(realPanHG) || esMayorDe9Cifras(realPanGR)) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores no deben superar las 9 cifras.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else if ("0".equals(planPanHG.getText()) || "0".equals(planPanGR.getText())) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores del plan no deben ser 0.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    calcularPorCiento(planPanHG, realPanHG, porCientoPanHG);
                    calcularPorCiento(planPanGR, realPanGR, porCientoPanGR);
                    int contador = Integer.parseInt(cantidad.getText());
                    double porCientoTemp1 = Double.parseDouble(realPanHG.getText()) / Double.parseDouble(planPanHG.getText()) * 100;
                    double porCientoTemp2 = Double.parseDouble(realPanGR.getText()) / Double.parseDouble(planPanGR.getText()) * 100;
                    int realTemp1 = 0, realTemp2 = 0;
                    double temporal1 = Double.parseDouble(realPanHG.getText());
                    double temporal2 = Double.parseDouble(realPanGR.getText());
                    while (contador > 0) {
                        if (Math.min(porCientoTemp1, porCientoTemp2) == porCientoTemp1) {
                            realTemp1++;
                            temporal1++;
                            porCientoTemp1 = (temporal1) / Double.parseDouble(planPanHG.getText()) * 100;
                            contador--;
                        } else {
                            realTemp2++;
                            temporal2++;
                            porCientoTemp2 = (temporal2) / Double.parseDouble(planPanGR.getText()) * 100;
                            contador--;
                        }
                    }
                    reparto1.setText(String.valueOf(realTemp1));
                    reparto2.setText(String.valueOf(realTemp2));
                    porCientoFinal1.setText(String.format("%.1f", porCientoTemp1));
                    porCientoFinal2.setText(String.format("%.1f", porCientoTemp2));
                    realFinal1.setText(String.valueOf(realTemp1 + Integer.parseInt(realPanHG.getText())));
                    realFinal2.setText(String.valueOf(realTemp2 + Integer.parseInt(realPanGR.getText())));
                    insertar.setEnabled(true);
                    insertarDatos.setEnabled(true);
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Aún existen campos vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else if (trd.isSelected()) {
            if (!cantidad.getText().isEmpty() && !planTrdHG.getText().isEmpty() && !planTrdGR.getText().isEmpty() && !realTrdHG.getText().isEmpty() && !realTrdGR.getText().isEmpty()) {
                if (esMayorDe9Cifras(cantidad) || esMayorDe9Cifras(planTrdHG) || esMayorDe9Cifras(planTrdGR) || esMayorDe9Cifras(realTrdHG) || esMayorDe9Cifras(realTrdGR)) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores no deben superar las 9 cifras.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else if ("0".equals(planTrdHG.getText()) || "0".equals(planTrdGR.getText())) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores del plan no deben ser 0.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    calcularPorCiento(planTrdHG, realTrdHG, porCientoTrdHG);
                    calcularPorCiento(planTrdGR, realTrdGR, porCientoTrdGR);
                    int contador = Integer.parseInt(cantidad.getText());
                    double porCientoTemp3 = Double.parseDouble(realTrdHG.getText()) / Double.parseDouble(planTrdHG.getText()) * 100;
                    double porCientoTemp4 = Double.parseDouble(realTrdGR.getText()) / Double.parseDouble(planTrdGR.getText()) * 100;
                    int realTemp3 = 0, realTemp4 = 0;
                    double temporal3 = Double.parseDouble(realTrdHG.getText());
                    double temporal4 = Double.parseDouble(realTrdGR.getText());
                    while (contador > 0) {
                        if (Math.min(porCientoTemp3, porCientoTemp4) == porCientoTemp3) {
                            realTemp3++;
                            temporal3++;
                            porCientoTemp3 = (temporal3) / Double.parseDouble(planTrdHG.getText()) * 100;
                            contador--;
                        } else {
                            realTemp4++;
                            temporal4++;
                            porCientoTemp4 = (temporal4) / Double.parseDouble(planTrdGR.getText()) * 100;
                            contador--;
                        }
                    }
                    reparto3.setText(String.valueOf(realTemp3));
                    reparto4.setText(String.valueOf(realTemp4));
                    porCientoFinal3.setText(String.format("%.1f", porCientoTemp3));
                    porCientoFinal4.setText(String.format("%.1f", porCientoTemp4));
                    realFinal3.setText(String.valueOf(realTemp3 + Integer.parseInt(realTrdHG.getText())));
                    realFinal4.setText(String.valueOf(realTemp4 + Integer.parseInt(realTrdGR.getText())));
                    insertar.setEnabled(true);
                    insertarDatos.setEnabled(true);
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Aún existen campos vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else if (caracol.isSelected()) {
            if (!cantidad.getText().isEmpty() && !planCarHG.getText().isEmpty() && !planCarGR.getText().isEmpty() && !realCarHG.getText().isEmpty() && !realCarGR.getText().isEmpty()) {
                if (esMayorDe9Cifras(cantidad) || esMayorDe9Cifras(planCarHG) || esMayorDe9Cifras(planCarGR) || esMayorDe9Cifras(realCarHG) || esMayorDe9Cifras(realCarGR)) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores no deben superar las 9 cifras", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else if ("0".equals(planCarHG.getText()) || "0".equals(planCarGR.getText())) {
                    JOptionPane.showMessageDialog(rootPane, "Los valores del plan no deben ser 0.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    calcularPorCiento(planCarHG, realCarHG, porCientoCarHG);
                    calcularPorCiento(planCarGR, realCarGR, porCientoCarGR);
                    int contador = Integer.parseInt(cantidad.getText());
                    double porCientoTemp5 = Double.parseDouble(realCarHG.getText()) / Double.parseDouble(planCarHG.getText()) * 100;
                    double porCientoTemp6 = Double.parseDouble(realCarGR.getText()) / Double.parseDouble(planCarGR.getText()) * 100;
                    int realTemp5 = 0, realTemp6 = 0;
                    double temporal5 = Double.parseDouble(realCarHG.getText());
                    double temporal6 = Double.parseDouble(realCarGR.getText());
                    while (contador > 0) {
                        if (Math.min(porCientoTemp5, porCientoTemp6) == porCientoTemp5) {
                            realTemp5++;
                            temporal5++;
                            porCientoTemp5 = (temporal5) / Double.parseDouble(planCarHG.getText()) * 100;
                            contador--;
                        } else {
                            realTemp6++;
                            temporal6++;
                            porCientoTemp6 = (temporal6) / Double.parseDouble(planCarGR.getText()) * 100;
                            contador--;
                        }
                    }
                    reparto5.setText(String.valueOf(realTemp5));
                    reparto6.setText(String.valueOf(realTemp6));
                    porCientoFinal5.setText(String.format("%.1f", porCientoTemp5));
                    porCientoFinal6.setText(String.format("%.1f", porCientoTemp6));
                    realFinal5.setText(String.valueOf(realTemp5 + Integer.parseInt(realCarHG.getText())));
                    realFinal6.setText(String.valueOf(realTemp6 + Integer.parseInt(realCarGR.getText())));
                    insertar.setEnabled(true);
                    insertarDatos.setEnabled(true);
                }
            } else {
                JOptionPane.showMessageDialog(rootPane, "Aún existen campos vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(rootPane, "Debe elegir al menos una cadena de tiendas.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_calcularActionPerformed

    private void itemActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemActualizarActionPerformed
        actualizarActionPerformed(evt);
    }//GEN-LAST:event_itemActualizarActionPerformed

    private void itemReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemReiniciarActionPerformed
        reiniciarActionPerformed(evt);
    }//GEN-LAST:event_itemReiniciarActionPerformed

    private void itemCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCalcularActionPerformed
        calcularActionPerformed(evt);
    }//GEN-LAST:event_itemCalcularActionPerformed

    private void insertarDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertarDatosActionPerformed
        insertarActionPerformed(evt);
    }//GEN-LAST:event_insertarDatosActionPerformed

    private void mostrarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mostrarTablaActionPerformed
        tabla.setModel(new javax.swing.table.DefaultTableModel(
                leerFichero(ficha, matriz), cabeceras));
        tabla.getModel().addTableModelListener(this);
        marcoTabla.setVisible(true);
    }//GEN-LAST:event_mostrarTablaActionPerformed

    private void guardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarActionPerformed
        int n = JOptionPane.showConfirmDialog(marcoTabla, "¿Estás seguro(a) de que guardar insertar los datos?", "Pregunta", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (n == JOptionPane.OK_OPTION) {
            escribirFichero();
            JOptionPane.showMessageDialog(marcoTabla, "Los valores fueron guardados correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(marcoTabla, "Los valores no fueron guardados en la base de datos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_guardarActionPerformed

    private void itemAcercaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAcercaActionPerformed
        marcoAcercaDe.setVisible(true);
    }//GEN-LAST:event_itemAcercaActionPerformed

    private void imprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_imprimirActionPerformed
        try {
            boolean completado = tabla.print();
            if (completado) {
                JOptionPane.showMessageDialog(marcoTabla, "Se imprimió correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(marcoTabla, "Se canceló la impresión.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } catch (PrinterException pe) {
            JOptionPane.showMessageDialog(marcoTabla, "Ocurrió un error al tratar de imprimir.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_imprimirActionPerformed

    @Override
    public void tableChanged(TableModelEvent e) {
        int fila = e.getFirstRow();
        int columna = e.getColumn();
        TableModel model = (TableModel) e.getSource();
        matriz[fila][columna] = model.getValueAt(fila, columna).toString();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;

                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Repartidor.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Repartidor().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton actualizar;
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton calcular;
    private javax.swing.JFormattedTextField cantidad;
    private javax.swing.JCheckBox caracol;
    private javax.swing.JLabel caracolGr;
    private javax.swing.JLabel caracolHg;
    private javax.swing.JComboBox codigo;
    private javax.swing.JLabel etiquetaCantidad;
    private javax.swing.JLabel etiquetaCodigo;
    private javax.swing.JLabel etiquetaPlan;
    private javax.swing.JLabel etiquetaPorCiento;
    private javax.swing.JLabel etiquetaPorCientoFinal;
    private javax.swing.JLabel etiquetaReal;
    private javax.swing.JLabel etiquetaRealFinal;
    private javax.swing.JLabel etiquetaReparto;
    private javax.swing.JButton guardar;
    private javax.swing.JButton imprimir;
    private javax.swing.JButton insertar;
    private javax.swing.JMenuItem insertarDatos;
    private javax.swing.JMenuItem itemAcerca;
    private javax.swing.JMenuItem itemActualizar;
    private javax.swing.JMenuItem itemCalcular;
    private javax.swing.JMenuItem itemMostrar;
    private javax.swing.JMenuItem itemReiniciar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JFrame marcoAcercaDe;
    private javax.swing.JFrame marcoTabla;
    private javax.swing.JMenu menuArchivo;
    private javax.swing.JMenu menuAyuda;
    private javax.swing.JButton mostrarTabla;
    private javax.swing.JLabel panamGr;
    private javax.swing.JLabel panamHg;
    private javax.swing.JCheckBox panamericana;
    private javax.swing.JPanel panelProducto;
    private javax.swing.JFormattedTextField planCarGR;
    private javax.swing.JFormattedTextField planCarHG;
    private javax.swing.JFormattedTextField planPanGR;
    private javax.swing.JFormattedTextField planPanHG;
    private javax.swing.JFormattedTextField planTrdGR;
    private javax.swing.JFormattedTextField planTrdHG;
    private javax.swing.JLabel porCientoCarGR;
    private javax.swing.JLabel porCientoCarHG;
    private javax.swing.JLabel porCientoFinal1;
    private javax.swing.JLabel porCientoFinal2;
    private javax.swing.JLabel porCientoFinal3;
    private javax.swing.JLabel porCientoFinal4;
    private javax.swing.JLabel porCientoFinal5;
    private javax.swing.JLabel porCientoFinal6;
    private javax.swing.JLabel porCientoPanGR;
    private javax.swing.JLabel porCientoPanHG;
    private javax.swing.JLabel porCientoTrdGR;
    private javax.swing.JLabel porCientoTrdHG;
    private javax.swing.JFormattedTextField realCarGR;
    private javax.swing.JFormattedTextField realCarHG;
    private javax.swing.JLabel realFinal1;
    private javax.swing.JLabel realFinal2;
    private javax.swing.JLabel realFinal3;
    private javax.swing.JLabel realFinal4;
    private javax.swing.JLabel realFinal5;
    private javax.swing.JLabel realFinal6;
    private javax.swing.JFormattedTextField realPanGR;
    private javax.swing.JFormattedTextField realPanHG;
    private javax.swing.JFormattedTextField realTrdGR;
    private javax.swing.JFormattedTextField realTrdHG;
    private javax.swing.JButton reiniciar;
    private javax.swing.JLabel reparto1;
    private javax.swing.JLabel reparto2;
    private javax.swing.JLabel reparto3;
    private javax.swing.JLabel reparto4;
    private javax.swing.JLabel reparto5;
    private javax.swing.JLabel reparto6;
    private javax.swing.JTable tabla;
    private javax.swing.JPanel tiendas;
    private javax.swing.JCheckBox trd;
    private javax.swing.JLabel trdGr;
    private javax.swing.JLabel trdHg;
    // End of variables declaration//GEN-END:variables
}
