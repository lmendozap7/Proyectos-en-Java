/*
 * DemoPanel.java
 *
 * Created on January 29, 2008, 6:51 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tablero;

/**
 *
 * @author edito
 */
  
  import java.awt.*;
import java.awt.FlowLayout;
import java.awt.FlowLayout;
import java.awt.color.ColorSpace;
  import java.awt.event.*;
import java.awt.image.ColorModel;
import java.awt.image.ImageObserver;
import java.awt.image.ImageProducer;
import java.util.LinkedList;
import java.util.Random;
import javax.print.attribute.standard.ColorSupported;
   import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.colorchooser.ColorChooserComponentFactory;
import javax.swing.plaf.synth.ColorType;
import org.w3c.dom.events.EventTarget;
import org.w3c.dom.views.AbstractView;
import java.util.*;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JMenuBar;
import java.awt.event.*;
import java.awt.Image.*;
import java.awt.image.*;
 public class DemoPanel extends JFrame implements ActionListener, ItemListener,Runnable
   {
     private JPanel panelBotones;
     private Sonidos sonido;
      private Celda label[][];
      private final int constante = 9;
     private static int row;
      private static int col;
      private Juego juego;
      private static Point tmpJugada = new Point();
      private static Point ultimo = new Point();
      private static boolean active = false;
      public static int bolasPuestas = 0;
      private LinkedList<Point> listaEmpty ;
      int[][] tablero = new int[constante][constante];
      java.util.Timer timer ;
      static LinkedList<Point> list;
      static Point anterior;
      public static int puntos = 0;
       private static Celda loco ;
       private static LinkedList<Point> eliminados;
        JLabel numero = new JLabel("0");
       Font estilo = new Font("Estilo",20,15);
       JMenuBar menubar;
       JMenu opciones;
       JMenuItem salir,iniciar ;
       JPanel ISgte = new JPanel();
       int[] color = new int[3];
       JLabel[] muestras = new JLabel[3];
       JPanel puntuacion = new JPanel(new GridLayout(1,2,1,0));
       JLabel lblsonido = new JLabel(new ImageIcon(getClass().getResource("/images/sonido.png")));
       JPanel izquierda = new JPanel(new GridLayout(3,1,0,3));
       JLabel izq = new JLabel(new ImageIcon(getClass().getResource("/images/184.gif")));
       JLabel der = new JLabel(new ImageIcon(getClass().getResource("/images/202.gif")));
       JLabel abajo = new JLabel(new ImageIcon(getClass().getResource("/images/195.gif")));
       JLabel Version = new JLabel("Made in UCI by Edito");
    // configurar GUI
      public DemoPanel()
    {
          super( "Cinco o mas (Version Edito)") ;
          sonido =  new Sonidos();
          setBackground(new Color(38,39,47));
          //setBackground(Color.PINK);
          iniciar();
     } // fin del constructor de DemoPanel
      
      public void iniciar(){
          juego = new Juego();
          setLayout(null);
         this.add(lblsonido);
         lblsonido.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sonido.silencio = !sonido.silencio;
                if(sonido.silencio){
                    lblsonido.setEnabled(false);
                }
                else
                    lblsonido.setEnabled(true);
            }
        });
        
        Version.setFont(new java.awt.Font("Trebuchet MS", 0, 12));
        Version.setForeground(new java.awt.Color(102, 102, 102));
        this.add(Version);
        Version.setBounds(10,530,Version.getPreferredSize().width,Version.getPreferredSize().height);
        izquierda.add(izq);
        izquierda.add(der);
        izquierda.add(abajo);
        this.add(izquierda);
        izquierda.setBounds(500,50,izquierda.getPreferredSize().width,izquierda.getPreferredSize().height);
         lblsonido.setToolTipText("Activar/Desactivar Sonido");
         lblsonido.setBounds(530,490,50,50);
           addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
         ISgte.setLayout(new GridLayout(1,3,2,0));
         for(int i = 0; i < 3; i++){
             muestras[i] = new JLabel();
             ISgte.add(muestras[i]);
             muestras[i].setToolTipText("Proximas Fichas");
         }
         this.add(ISgte);
         ISgte.setBounds(10,10,100,50);
         menubar = new JMenuBar();
         opciones = new JMenu("Opciones");
         iniciar = new JMenuItem("Iniciar Juego",new javax.swing. ImageIcon (getClass().getResource("/images/icon_redface.gif")));
         iniciar.addActionListener(this);
         salir = new JMenuItem("Salir",new javax.swing. ImageIcon (getClass().getResource("/images/cancelar.png")));
         salir.addActionListener(this);
         //menubar.setBorderPainted(true);
         menubar.setOpaque(true);
         menubar.setBackground(new Color(238,238,238));
         menubar.setBackground(new Color(90));
         opciones.setForeground(new Color(911111));
         opciones.setFont(estilo);
         this.setJMenuBar(menubar);
         opciones.add(iniciar);
         opciones.add(salir);
         menubar.add(opciones);
       JLabel puntos = new JLabel("Puntuacion:");
        puntos.setForeground(Color.BLUE);
       puntos.setFont(new Font(Font.MONOSPACED,Font.TRUETYPE_FONT,12));
       puntuacion.add(puntos);
       numero.setForeground(Color.BLUE);
       numero.setFont(new Font(Font.MONOSPACED,Font.TRUETYPE_FONT,12));
       puntuacion.add(numero);
       this.add(puntuacion);
       puntuacion.setBounds(400,0,200,20);
       
    label = new Celda[constante][constante];
    panelBotones = new JPanel();
    panelBotones.setBackground(Color.YELLOW);
    panelBotones.setLayout( new GridLayout(constante,constante,1,1));
    //panelBotones.set
     listaEmpty = new LinkedList();  
       // crear y agregar botones
         for (  row  = 0; row < constante; row++ ) {
           for( col = 0; col < constante; col++ ){
               label[row][col] = new Celda();
              label[row][col].setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo.png")));
              label[row][col].setToolTipText("Casilla del Tablero");
               label[row][col].setPosition(row,col);
               listaEmpty.add(label[row][col].getPosition());
               panelBotones.add(label[row][col]);
                label[row][col].addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseClicked(MouseEvent e){
                        cambiar(e.getComponent());
                    }
                });
                    
           }
          }
          
       setVisible( true );
        add(panelBotones, BorderLayout.SOUTH );
        panelBotones.setBounds(10,60,450,450);
        
        //PonerBolas();
  pack();
      }
   
   
     
     public void PonerBolas(int[] color){
         int punto;
         Point point;
         for(int i = 0; i < 3; i++){
             if(bolasPuestas < 80){
             punto = new Random().nextInt() % listaEmpty.size();
             if(punto < 0)
                 punto *= -1;
             point = new Point();
             point.setLocation(listaEmpty.remove(punto));
            label[point.x][point.y].setHasBall(true);
             tablero[point.x][point.y] = color[i] + 1;
             label[point.x][point.y].setBola(color[i] + 1);
             switch (color[i]){
                 case 0 :
                     label[point.x][point.y].setIcon(new javax.swing.ImageIcon(
                             getClass().getResource("/images/amar.PNG")));
                              break;
                 case 1 :
                     label[point.x][point.y].setIcon(new javax.swing.ImageIcon(
                             getClass().getResource("/images/azul.PNG")));break;
                 case 2 :
                     label[point.x][point.y].setIcon(new javax.swing.ImageIcon(
                             getClass().getResource("/images/cla.PNG")));break;
                 case 3 :
                     label[point.x][point.y].setIcon(new javax.swing.ImageIcon(
                             getClass().getResource("/images/fof.PNG")));break;
                 case 4 :
                     label[point.x][point.y].setIcon(new javax.swing.ImageIcon(
                             getClass().getResource("/images/rojo.PNG")));break;
                 case 5 :
                     label[point.x][point.y].setIcon(new javax.swing.ImageIcon(
                             getClass().getResource("/images/ver.PNG")));break;
                 case 6 :
                     label[point.x][point.y].setIcon(new javax.swing.ImageIcon(
                             getClass().getResource("/images/vio.PNG")));break;
             }
             ++ bolasPuestas ;
             eliminados = juego.Explotar(tablero,point);
             Eliminar(eliminados);
             }
             else{
                 
                  sonido.Perdio();
                 JOptionPane.showMessageDialog(this,"Perdiste jajajajaj!!!","jajaja",JOptionPane.ERROR_MESSAGE);
                 panelBotones.setEnabled(false);
                 panelBotones.validate();
                break;
                 
             }
         }
     }
     
     public final void cambiar(Component componente){
         loco = (Celda) componente;
        if(loco.isHasBall()){
             if(loco.getPosition().x == tmpJugada.x && loco.getPosition().y == tmpJugada.y){
                 if(loco.isActive()){
                     loco.setIcon(loco.getPng());
                     loco.setActive(false);
                    active = false;
                 }
                 else{
                    loco.setIcon(loco.getGif()); 
                    loco.setActive(true);
                    active = true;
                 }
                  
                 sonido.sonidoFicha();
             }
             else{
             if(active)
            label[tmpJugada.x][tmpJugada.y].setIcon(label[tmpJugada.x][tmpJugada.y].getPng());
           tmpJugada.setLocation(loco.getPosition().x,loco.getPosition().y);
           loco.setIcon(loco.getGif());
           loco.setActive(true);
            active = true;
            sonido.sonidoFicha();
             }
        }
        else if(!loco.isHasBall() && active){
            if(Caminar(tmpJugada,loco.getPosition())){
                 active = false;
                 loco.setHasBall(true);
                loco.setBola(label[tmpJugada.x][tmpJugada.y].getBola());
                 tablero[loco.getPosition().x][loco.getPosition().y] = 
                         loco.getBola();
                 tablero[tmpJugada.x][tmpJugada.y] = 0;
                 Point tmp = loco.getPosition();
                 listaEmpty.add(new Point(tmpJugada));
                 listaEmpty.remove(new Point(tmp));
                 label[tmpJugada.x][tmpJugada.y].setHasBall(false);
                 label[tmpJugada.x][tmpJugada.y].setBola(null);
                 eliminados = juego.Explotar(this.tablero,loco.getPosition());
                ultimo.setLocation(loco.getPosition());
                sonido.Recorrido();
            }
        }
     }
     
     public boolean Caminar(Point inicio, Point fin){
         list = juego.Camino(tablero,inicio,fin);
         if(list != null){
         anterior = list.remove();
         int tamano = list.size();
         int cont = 0;
        timer = new java.util.Timer();
         timer.schedule(new TimerTask(){
             public void run() {
                 if(!list.isEmpty()){
                     Point tmp = list.remove();
                     label[tmp.x][tmp.y].setIcon(label[anterior.x][anterior.y].getIcon());
                     label[anterior.x][anterior.y].setIcon(new javax.swing.ImageIcon(
                             getClass().getResource("/images/fondo.png")));
                     anterior.setLocation(tmp.x,tmp.y);
                 }
                 else{
                     label[ultimo.x][ultimo.y].setIcon(
                label[ultimo.x][ultimo.y].getPng());
                     label[ultimo.x][ultimo.y].setActive(false);
                     if(!Manda())
                        CrearBolas();
                     timer.cancel();
                   
                 }
             }
         },0,100);
     return true;      
     }
         sonido.Error();
        new JOptionPane().showMessageDialog(new JFrame(),"Jugada Imposible","Error",JOptionPane.ERROR_MESSAGE);
        
         
     return false;
     }
     
     public boolean Eliminar(LinkedList<Point> lista){
         if(!lista.isEmpty()){
             puntos += lista.size() * (lista.size() / 2) - lista.size() / 2;
             Point tmp = new Point();
             while(!lista.isEmpty()){
                tmp = lista.pop();
                label[tmp.x][tmp.y].setIcon(new javax.swing.ImageIcon(
                        getClass().getResource("/images/fondo.png")));
                label[tmp.x][tmp.y].setBola(null);
                label[tmp.x][tmp.y].setHasBall(false);
                label[tmp.x][tmp.y].setPosition(tmp.x,tmp.y);
                listaEmpty.add(new Point(tmp));
                tablero[tmp.x][tmp.y] = 0;
                bolasPuestas --;
                numero.setText(""+puntos);
             }
             sonido.Exploto();
             return true;
        }
        
         return false;
     }
     
     public boolean Manda(){
       // label[tmp.x][tmp.y].setIcon(label[tmp.x][tmp.y].getPng());
         return Eliminar(eliminados);
     }
     
     public void actionPerformed(ActionEvent e) {
         JMenuItem tmp = (JMenuItem)e.getSource();
         if(tmp.getText() == "Salir")
            System.exit(0);
         Reiniciar();
    }

    public void itemStateChanged(ItemEvent e) {
    }
    
    public void Reiniciar(){
        panelBotones.setEnabled(true);
        iniciar.setText("Reiniciar Juego");
        numero.setText("0");
        listaEmpty = new LinkedList();
        juego = new Juego();
        tablero = new int[constante][constante];
        puntos = 0;
        bolasPuestas = 0;
        for(row = 0; row < constante; row++){
            for(col = 0; col < constante; col++){
                 label[row][col].setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fondo.png")));
               label[row][col].setPosition(row,col);
               listaEmpty.add(new Point(label[row][col].getPosition()));
               label[row][col].setHasBall(false);
            }
        }
        
        CrearBolas();
    }
    
    public void CrearBolas(){
        int[] color = new int[3];
        for(int i = 0; i < 3 ; i++){
            color[i] = new Random().nextInt() % 7;
            if(color[i] < 0){
                color[i] *= -1;
            }
        }
        if(bolasPuestas == 0){
           PonerBolas(color);
            for(int i = 0; i < 3 ; i++){
                this.color[i] = new Random().nextInt() % 7;
                if(this.color[i] < 0){
                    this.color[i] *= -1;
            }
         }
       }
        else{
            PonerBolas(this.color);
            this.color = Arrays.copyOf(color,color.length);
        }
        actualizar();
    }

    private void actualizar() {
        JLabel label1;
        for(int i = 0; i < 3; i++){
           
             switch (this.color[i]){
                 case 0 :
                        muestras[i].setIcon(new ImageIcon(getClass().getResource("/images/l.png")));
                        break;
                 case 1 :
                     muestras[i].setIcon(new ImageIcon(getClass().getResource("/images/a.png")));
                     break;
                 case 2 :
                     muestras[i].setIcon(new ImageIcon(getClass().getResource("/images/c.PNG")));
                     break;
                 case 3 :
                     muestras[i].setIcon(new ImageIcon(getClass().getResource("/images/f.PNG")));
                     break;
                 case 4 :
                     muestras[i].setIcon(new ImageIcon(getClass().getResource("/images/r.PNG")));
                     break;
                 case 5 :
                     muestras[i].setIcon(new ImageIcon(getClass().getResource("/images/v1.PNG")));
                     break;
                case 6 :
                    muestras[i].setIcon(new ImageIcon(getClass().getResource("/images/v2.PNG")));
                   break;
             }
        }
        
    }

   
    public void run() {
        
    }
    
          

     
   
  } // fin de la clase DemoPanel