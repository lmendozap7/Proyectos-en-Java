package pkgInterfazClass;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import java.awt.GridLayout;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Random;
import javax.swing.JLabel;
import pkgGameClass.*;
import pkgGameClass.List;
import pkgGameClass.RankingScore;

public class frmGame extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    //controles Menu Archivo
    private javax.swing.JMenuItem subMenuAbout;
    private javax.swing.JMenuItem subMenuExit;
    private javax.swing.JMenu menuFile;
    private javax.swing.JMenu menuHelp;
    private javax.swing.JMenuItem subMenuNewGame;
    private javax.swing.JMenuItem subMenuPause;
    private javax.swing.JMenuItem subMenuRanking;
    private javax.swing.JMenuItem subMenuHelp;
    private javax.swing.JMenuBar jMenuBar1;

    //paneles
    private JPanel panel_game = null;
    private JPanel panel_game_area = null;
    private JPanel panel_state = null;
    private JPanel panel_next_piece = null;

    private final JButton[][] array = new JButton[20][10];
    private final JButton[][] matriz_next = new JButton[4][4];
    private JButton casillas;

    //otros controles
    private frmRanking frm_ranking;
    private Timer clock;

    //labels
    private JLabel nivel = null;
    private JLabel linea = null;
    private JLabel score = null;
    private JLabel lbl_next_piece = null;
    private JLabel lbl_titulo = null;

    //variables del juego
    private Piece pieza = frmGame.RandomPiece();
    private Piece proxima_pieza = frmGame.RandomPiece();
    private RankingScore ranking;
    private Player player = new Player();
    private final int speedIncrement = 50; //incremento de la velosidad por niveles
    private int speed = 500;
    private final int[][] aux_array = new int[20][10];
    private EGameStatus game_status = EGameStatus.Stoped;
    private final EMoveType move_type = EMoveType.MoveDown;

    //contructor y metodos de la interfaz
    public frmGame() {
        super();
        initialize();

        this.setLocation(300, 0);

        frm_ranking = new frmRanking(ranking);

        NewGame();
    }

    private void initialize() {

        //inicializar menu
        jMenuBar1 = new javax.swing.JMenuBar();
        menuFile = new javax.swing.JMenu();
        subMenuNewGame = new javax.swing.JMenuItem();
        subMenuPause = new javax.swing.JMenuItem();
        subMenuRanking = new javax.swing.JMenuItem();
        subMenuExit = new javax.swing.JMenuItem();
        menuHelp = new javax.swing.JMenu();
        subMenuAbout = new javax.swing.JMenuItem();
        subMenuHelp = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        menuFile.setText("File");
        subMenuNewGame.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F2, 0));
        subMenuNewGame.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NewGameActionPerformed(evt);
            }
        });
        subMenuNewGame.setLabel("New Game");
        menuFile.add(subMenuNewGame);

        subMenuPause.setLabel("Pause");
        subMenuPause.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F3, 0));
        subMenuPause.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PauseActionPerformed(evt);
            }
        });
        menuFile.add(subMenuPause);

        subMenuRanking.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F4, 0));
        subMenuRanking.setLabel("Ranking");
        subMenuRanking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RankingActionPerformed(evt);
            }
        });
        menuFile.add(subMenuRanking);

        subMenuExit.setLabel("Exit");
        subMenuExit.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, 0));
        subMenuExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitActionPerformed(evt);
            }
        });
        menuFile.add(subMenuExit);

        jMenuBar1.add(menuFile);

        menuHelp.setText("Help");
        menuHelp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HelpActionPerformed(evt);
            }
        });

        subMenuAbout.setText("About");
        menuHelp.add(subMenuAbout);

        subMenuHelp.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F1, 0));
        subMenuHelp.setText("Help");
        subMenuHelp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SHelpActionPerformed(evt);
            }
        });
        menuHelp.add(subMenuHelp);

        jMenuBar1.add(menuHelp);

        setJMenuBar(jMenuBar1);
        //fin de diseño de la barra de herramientas

        //inicializacion del timer        
        clock = new Timer(speed, this);

        this.setFocusable(true);
        this.setSize(435, 620);
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                clock.stop();
            }
        });

        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setMinimumSize(new java.awt.Dimension(435, 620));

        //agregar el container a la interfaz que contiene los tres paneles de visualizacion        
        this.setContentPane(getPanel_Game());

        this.setTitle("Tetris Game");
        for (int x = 0; x < 20; x++) {
            for (int y = 0; y < 10; y++) {
                casillas = new JButton();
                casillas.setVisible(false);
                array[x][y] = casillas;
                panel_game_area.add(array[x][y]);
            }
        }

        //capturar el evento de cuando se presiona una tecla en la interfaz
        this.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                KeyPreesed_GameArea(e);
            }
        });

        //capturar el evento cuando la ventana cambia de tamaño
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });

        //capturar evento para cerrar el programa
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowDeactivated(java.awt.event.WindowEvent evt) {
                windowsDeactivate(evt);
            }
        });

        //incicializar memoria para la matriz siguiente
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                casillas = new JButton();
                casillas.setVisible(false);
                matriz_next[i][j] = casillas;
                panel_next_piece.add(matriz_next[i][j]);
            }
        }

        boolean test = Load_Ranking(); //preguntar si se pudo cargar el ranking        
        if (!test) {
            ranking = new RankingScore();
            SaveRanking_Score(ranking);
        }

        frm_ranking = new frmRanking(ranking);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmGame().setVisible(true);
            }
        });
    }

    public void actionPerformed(ActionEvent arg0) {
        MovePiece(EMoveType.MoveDown);
    }

    private void KeyPreesed_GameArea(final java.awt.event.KeyEvent e) {

        int key = e.getKeyCode();
        if (game_status == EGameStatus.Playing) {
            switch (key) {
                case 32: //Block_Space para que baje rapido
                    MovePiece(EMoveType.MoveDownFast);
                    break;
                case 37: //Left mover para la izquierda
                    clock.setDelay(speed + 100);
                    MovePiece(EMoveType.MoveLeft);
                    clock.setDelay(speed - 100);
                    break;
                case 38: //Up rotar en sentido de las manesillas
                    clock.setDelay(speed + 100);
                    MovePiece(EMoveType.TurnRight);
                    clock.setDelay(speed - 100);
                    break;
                case 39: //Right mover para la derecha
                    clock.setDelay(speed + 100);
                    MovePiece(EMoveType.MoveRight);
                    clock.setDelay(speed - 100);
                    break;
                case 40: //Down bajar rapido                            
                    MovePiece(EMoveType.MoveDownFast);
                    break;
                case 80: //P poner juevo en pausa
                    TogglePause();
                    break;
                case 83:
                    clock.stop();
                    clock.restart();
                    break;
                case 82: //R
                    clock.stop();
                    Show_Ranquin();
                    clock.restart();
                    break;
            }
        } else //si el juego esta en pausa
        {
            switch (key) {
                case 82: //R
                    Show_Ranquin();
                    break;
            }
        }
    }

    private void formComponentResized(java.awt.event.ComponentEvent evt) {

        //tamño normal de la ventana  this.getWidth(): 435 y this.getHeight(): 620
        //tamaño normal del panel area de juego x:20, y:50, width:250, height:500
        int new_height_game_area = (int) this.getHeight() - 120;

        int falta = new_height_game_area % 20;

        new_height_game_area = falta < 10 ? new_height_game_area - falta : new_height_game_area + 20 - falta;

        panel_game_area.setSize(new_height_game_area / 2 + 10, new_height_game_area);

        int new_left = (int) (this.getWidth() - panel_game_area.getWidth() - 15 - panel_next_piece.getWidth()) / 2;
        panel_game_area.setLocation(new_left, (int) panel_game_area.getY());

        lbl_titulo.setLocation(new_left, (int) lbl_titulo.getY());

        int new_left_next_piece = (int) (panel_game_area.getX() + panel_game_area.getWidth() + 15);
        lbl_next_piece.setLocation(new_left_next_piece, (int) panel_game_area.getLocation().getY());

        panel_next_piece.setLocation(new_left_next_piece, (int) lbl_next_piece.getY() + (int) lbl_next_piece.getHeight());

        panel_state.setLocation(new_left_next_piece, (int) panel_next_piece.getY() + (int) panel_next_piece.getHeight() + 15);
    }

    private void windowsDeactivate(java.awt.event.WindowEvent evt) {
// TODO add your handling code here:

    }

    //metodos de los paneles area de juego, el de proxima pieza y el de estado del juego
    private JPanel getPanel_Game() {
        if (panel_game == null) {

            //inicializar label titulo
            lbl_titulo = new JLabel();
            lbl_titulo.setBounds(20, 6, 447, 37);
            lbl_titulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            lbl_titulo.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD
                    | java.awt.Font.ITALIC, 24));
            lbl_titulo.setText("TetrisGame Java Edition 2.8");

            panel_game = new JPanel();
            panel_game.setLayout(null);
            panel_game.setBackground(new java.awt.Color(75, 172, 198));

            //cambiar paneles de posicion cuando la ventana cambie de tamaño
            //panel_game.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 25, 25));
            //editarle el layout al panel del area de juego, para que se mueva dentro de la ventana cuando cambia de tamaño
            panel_game_area = getPanel_GameArea();

            panel_game.add(panel_game_area, null);

            //editarle el layout al panel de estado, para que se mueva dentro de la ventana cuando cambia de tamaño
            panel_state = getPanel_State();

            panel_game.add(panel_state, null);

            //editarle el layout al panel de siguiente pieza, para que se mueva dentro de la ventana cuando cambia de tamaño
            panel_next_piece = getPanel_NextPiece();

            panel_game.add(panel_next_piece, null);
            //los tres paneles principales han quedado agregados y configurada la posicion relativa (Layout)

            panel_game.add(lbl_next_piece, null);
            panel_game.add(lbl_titulo, null);
        }
        return panel_game;
    }

    private JPanel getPanel_GameArea() {
        if (panel_game_area == null) {
            GridLayout gridLayout = new GridLayout(20, 10);
            panel_game_area = new JPanel();
            panel_game_area.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            java.awt.SystemColor.desktop, 5),
                    javax.swing.BorderFactory.createLineBorder(
                            java.awt.SystemColor.activeCaptionBorder, 5)));
            panel_game_area.setBackground(java.awt.Color.black);
            panel_game_area.setLayout(gridLayout);
            panel_game_area.setBounds(20, 50, 250, 500);
        }
        return panel_game_area;
    }

    private JPanel getPanel_NextPiece() {
        if (panel_next_piece == null) {

            //adicionar un label encima del panel de siguiente pieza
            lbl_next_piece = new JLabel();
            lbl_next_piece.setBounds(285, 48, 129, 37);
            lbl_next_piece.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 14));
            lbl_next_piece.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            lbl_next_piece.setText("Next Piece");

            panel_next_piece = new JPanel();
            panel_next_piece.setMinimumSize(new Dimension(120, 120));
            panel_next_piece.setLayout(new GridLayout(4, 4));
            panel_next_piece.setBounds(285, 88, 120, 120);
            panel_next_piece.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            java.awt.SystemColor.desktop, 5),
                    javax.swing.BorderFactory.createLineBorder(
                            java.awt.SystemColor.inactiveCaptionBorder, 5)));
            panel_next_piece.setFont(new java.awt.Font("Elephant", java.awt.Font.BOLD, 12));
            panel_next_piece.setBackground(java.awt.Color.black);
        }
        return panel_next_piece;
    }

    private JPanel getPanel_State() {
        if (panel_state == null) {
            nivel = new JLabel();
            nivel.setText("");
            nivel.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 12));
            nivel.setForeground(java.awt.Color.white);
            nivel.setBounds(5, 5, 110, 20);
            score = new JLabel();
            score.setBounds(5, 65, 110, 20);
            score.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 12));
            score.setForeground(java.awt.Color.white);
            score.setText("");
            linea = new JLabel();
            linea.setBounds(5, 35, 110, 20);
            linea.setFont(new java.awt.Font("Dialog", java.awt.Font.BOLD, 12));
            linea.setForeground(java.awt.Color.white);
            linea.setText("");
            panel_state = new JPanel();
            panel_state.setLayout(null);
            panel_state.setBounds(285, 230, 120, 93);
            panel_state.setBackground(java.awt.Color.black);
            panel_state.add(nivel, null);
            panel_state.add(linea, null);
            panel_state.add(score, null);
        }
        return panel_state;
    }

    private void ClearPanel_NextPiece() {

        //borrar matriz proxima pieza
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matriz_next[i][j].setVisible(false);
            }
        }
    }

    public void DrawPiece() {
        //Pintar la posicion actual de la pieza dentro de la matriz array
        for (int i = pieza.getTop(); i <= pieza.getBottom(); i++) {
            for (int j = pieza.getLeft(); j <= pieza.getRight(); j++) {
                if (pieza.getMatriz()[i][j]) {
                    array[pieza.getX() + i][pieza.getY() + j].setBackground(pieza.getColor());
                    array[pieza.getX() + i][pieza.getY() + j].setVisible(true);
                }
            }
        }
    }

    public void DrawNextPiece() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                matriz_next[i][j].setVisible(proxima_pieza.getMatriz()[i][j]);
                matriz_next[i][j].setBackground(proxima_pieza.getColor());
            }
        }
    }

    public void UndrawPiece() {
        //borrar posicion actual de la pieza dentro de la matriz array
        for (int i = pieza.getTop(); i <= pieza.getBottom(); i++) {
            for (int j = pieza.getLeft(); j <= pieza.getRight(); j++) {
                if (pieza.getMatriz()[i][j]) {
                    array[pieza.getX() + i][pieza.getY() + j].setVisible(false);
                }
            }
        }
    }

    //metodos del negocio del juego
    private void NewGame() {

        pieza = frmGame.RandomPiece();
        proxima_pieza = frmGame.RandomPiece();
        player = new Player();
        speed = 500;

        DrawNextPiece();
        Check_Level();
        UpdatePanel_State();
        ResetGameArea();
        Draw_LevelColor();
        clock.restart();
        game_status = EGameStatus.Playing;
    }

    public void FinishOrNextPiece() {
        int p = 0; //comprobar si la segunda linea de arriba hacia abajo esta ocupada, para FinishOrNextPiece
        for (int e = 0; e < 10; e++) {
            if (array[2][e].isVisible() == true) {
                p++;
            }
        }

        //JOptionPane.showMessageDialog(this,"esto es una prueba", "prueba", JOptionPane.INFORMATION_MESSAGE);
        if (p == 0) {
            pieza = proxima_pieza;
            proxima_pieza = frmGame.RandomPiece();
            Remove_Rows(); //remueve las filas que estan llenas completas y chequea el cambio de nivel
            clock.setDelay(speed);
            DrawNextPiece();
        }

        if (p != 0) {//game over
            clock.stop();
            game_status = EGameStatus.Stoped;

            if (ranking.IsNewRecord(player.getScore())) {
                //Pintar GAME RECORD en pantalla
                int[][] matriz_game_record = getMatrixGameRecord();
                DrawMatrizGame(matriz_game_record);

                String name = JOptionPane.showInputDialog(this, "Enter your name:", "New Record. CONGRATULATIONS!!!", JOptionPane.INFORMATION_MESSAGE);
                player.setName(name);
                ranking.AddPlayerRanking(player);
                SaveRanking_Score(ranking);

            } else {
                //si no es un nuevo record, escribir GAME OVER en pantalla
                int[][] matrix_game_over = getMatrixGameOver();
                DrawMatrizGame(matrix_game_over);
            }
            ClearPanel_NextPiece();
        }
    }

    public void MovePiece(EMoveType move_type) {

        switch (move_type) {
            case MoveRight:
                TryMove(pieza.getX(), pieza.getY() + 1);
                break;
            case MoveLeft:
                TryMove(pieza.getX(), pieza.getY() - 1);
                break;
            case TurnRight:
                TurnRightPiece();
                break;
            case TurnLeft:
                TurnLeftPiece();
                break;
            case MoveDown:
                TryMove(pieza.getX() + 1, pieza.getY());
                break;
            case MoveDownFast:
                clock.setDelay(3);
                break;
        }
    }

    public boolean TryMove(int x, int y) {

        if (x + pieza.getBottom() >= 20) {
            FinishOrNextPiece();
            return false;
        }

        if (y + pieza.getLeft() < 0 || y + pieza.getRight() > 9) {
            return false;
        }

        UndrawPiece();

        for (int i = pieza.getTop(); i <= pieza.getBottom(); i++) {
            for (int j = pieza.getLeft(); j <= pieza.getRight(); j++) {
                if (pieza.getMatriz()[i][j] && array[x + i][y + j].isVisible()) {
                    DrawPiece();
                    if (x > pieza.getX()) {
                        FinishOrNextPiece();
                    }
                    return false;
                }
            }
        }

        //pintar la pieza en la nueva posicion dentro de la matriz array
        for (int i = pieza.getTop(); i <= pieza.getBottom(); i++) {
            for (int j = pieza.getLeft(); j <= pieza.getRight(); j++) {
                if (pieza.getMatriz()[i][j]) {
                    array[x + i][y + j].setVisible(true);
                    array[x + i][y + j].setBackground(pieza.getColor());
                }
            }
        }
        pieza.setX(x);
        pieza.setY(y);
        return true;
    }

    public void TurnRightPiece() {

        UndrawPiece();
        pieza.TurnRight();

        boolean test = true;

        if (pieza.getX() + pieza.getBottom() >= 20) {
            test = false;
        }

        if (pieza.getY() + pieza.getLeft() < 0 || pieza.getY() + pieza.getRight() > 9) {
            test = false;
        }

        if (test) {
            for (int i = pieza.getTop(); i <= pieza.getBottom(); i++) {
                for (int j = pieza.getLeft(); j <= pieza.getRight(); j++) {
                    if (pieza.getMatriz()[i][j] && array[pieza.getX() + i][pieza.getY() + j].isVisible()) {
                        test = false;
                        break;
                    }
                }
                if (!test) {
                    break;
                }
            }
        }

        if (!test) {
            pieza.TurnLeft(); //ranking no puede moverse, roto la matriz a la forma anterior
        }
        DrawPiece();
    }

    public void TurnLeftPiece() {

        UndrawPiece();
        pieza.TurnLeft();

        boolean test = true;

        if (pieza.getX() + pieza.getBottom() >= 20) {
            test = false;
        }

        if (pieza.getY() + pieza.getLeft() < 0 || pieza.getY() + pieza.getRight() > 9) {
            test = false;
        }

        if (test) {
            for (int i = pieza.getTop(); i <= pieza.getBottom(); i++) {
                for (int j = pieza.getLeft(); j <= pieza.getRight(); j++) {
                    if (pieza.getMatriz()[i][j] && array[pieza.getX() + i][pieza.getY() + j].isVisible()) {
                        test = false;
                        break;
                    }
                }
                if (!test) {
                    break;
                }
            }
        }

        if (!test) {
            pieza.TurnRight(); //ranking no puede moverse, roto la matriz a la forma anterior
        }
        DrawPiece();
    }

    public void UpdatePanel_State() {
        nivel.setText("Level: " + player.getLevel());
        linea.setText("Delete Lines: " + player.getDel_lines());
        score.setText("Score: " + player.getScore());

    }

    public void Check_Level() {
        if (player.getDel_lines() > 0 && player.getDel_lines() % 10 == 0) {
            speed -= speedIncrement;
            player.addScore(50); //sumar 50 puntos por pasar de nivel
            player.upLevel(); //subir nivel
            Draw_LevelColor();
        }
    }

    private void Stop_Game() {
        if (clock.isRunning()) {
            clock.stop();
            game_status = EGameStatus.Stoped;
        }
    }

    private void TogglePause() {

        if (game_status == EGameStatus.Playing) {
            clock.stop();
            game_status = EGameStatus.Paused;

            //antes de limpiar el area de juego debemos salvar el estado actual en una matriz auxiliar, para que no se pierda al borrar la pantalla
            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < 10; j++) {
                    aux_array[i][j] = array[i][j].isVisible() ? 1 : 0;
                }
            }

            //Pintar GAME PAUSE en pantalla
            int[][] matrix_pause = getMatrixPause();
            DrawMatrizGame(matrix_pause);
            ClearPanel_NextPiece();
        } else if (game_status == EGameStatus.Paused) {

            DrawMatrizGame(aux_array);
            DrawNextPiece();
            clock.restart();
            game_status = EGameStatus.Playing;
        }
    }

    public void Show_Ranquin() {

        if (game_status == EGameStatus.Playing) {
            TogglePause();
        }

        frm_ranking.setRanking(ranking);
        frm_ranking.setVisible(true);
    }

    private void DrawMatrizGame(int[][] matriz) {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 10; j++) {
                array[i][j].setVisible(matriz[i][j] == 1);
            }
        }
    }

    private void ResetGameArea() {

        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 10; j++) {
                array[i][j].setVisible(false);
            }
        }
    }

    public static Piece RandomPiece() {
        Random num = new Random();
        List<Piece> piezas = new List<Piece>();

        piezas.AddRange(new Piece[]{new Square(),
            new Barra(),
            new Te(),
            new Zeta(),
            new Ele(),
            new ZetaI(),
            new EleI()

        });

        return piezas.getItem(num.nextInt(piezas.getCount()));
    }

    public void Remove_Rows() {

        int ct = 0;
        for (int i = 19; i > 0; i--) {
            for (int j = 0; j < 10; j++) {
                if (array[i][j].isVisible() == true) {
                    ct++;
                }
            }

            if (ct == 10) {
                for (int t = 0; t < 10; t++) {
                    array[i][t].setVisible(false);
                }

                for (int m = i - 1; m > 0; m--) {
                    for (int n = 0; n < 10; n++) {
                        if (array[m][n].isVisible() == true) {
                            array[m][n].setVisible(false);
                            array[m + 1][n].setVisible(true);
                        }
                    }
                }

                player.addDel_Lines(1);
                i++;
                Check_Level();
                int scoreByDelLine = (11 - speed / speedIncrement) * speedIncrement;
                player.addScore(scoreByDelLine);
                UpdatePanel_State();
            }
            ct = 0;
        }
    }

    public boolean Load_Ranking() {
        try {
            FileInputStream file = new FileInputStream("ranking.rkg");
            ObjectInputStream output = new ObjectInputStream(file);
            ranking = (RankingScore) output.readObject();
            output.close();
            return true;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Have been occur a error while trying to Load new ranking.\n\nDetail:\n" + ex.getMessage(), "Error Loading Ranking", JOptionPane.ERROR_MESSAGE);
        }

        return false;
    }

    public void SaveRanking_Score(RankingScore ranking_obj) {
        try {
            FileOutputStream file = new FileOutputStream("ranking.rkg");
            ObjectOutputStream output = new ObjectOutputStream(file);
            output.writeObject(ranking_obj);
            output.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Have been occur a error while trying to save new ranking.\n\nDetail:\n" + ex.getMessage(), "Error Saving Ranking", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void Draw_LevelColor() {
        Color new_color = getColorLevel(player.getLevel());
        panel_game.setBackground(new_color);
    }

    public Color getColorLevel(int level) {

        Color[] colors = new Color[]{
            new java.awt.Color(75, 172, 198), //nivel 1 ... verde suabe
            new java.awt.Color(250, 74, 26), //nivel 2 ... ULTIMO ROJO DEL 2007
            new java.awt.Color(60, 154, 212), //nivel 3 ... AZUL DEL FUTURO
            new java.awt.Color(155, 187, 89), //nivel 4 verde de hanni                                        
            new java.awt.Color(0, 64, 104), //nivel 5 azul fuerte comico
            new java.awt.Color(133, 2, 17), //nivel 6 rojo fuerte comico
            new java.awt.Color(255, 225, 151), //nivel 7 amarillo naranja 
            new java.awt.Color(245, 181, 103), //nivel 8 naranja de los dinosaurios
            new java.awt.Color(255, 150, 186), // nivel 9 rosadito
            new java.awt.Color(236, 158, 158), // nivel 10 rojito                                       
            new java.awt.Color(133, 2, 17), // nivel 11 y ultimoooooooo                                      
            new java.awt.Color(157, 136, 190) //duedo que pa alguien
        };

        if (level >= colors.length) {
            return colors[colors.length - 1];
        }

        if (level < 1) {
            return colors[0];
        }

        return colors[level - 1];
    }

    //matricez que pintan mensajes en el area del escritorio...
    private int[][] getMatrixPause() {

        return new int[][]{new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 0, 0, 0, 0, 0, 1, 0, 0},
        new int[]{0, 1, 0, 0, 0, 1, 1, 1, 0, 0},
        new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        new int[]{0, 0, 1, 0, 0, 0, 1, 0, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 0, 1, 0, 1, 0, 1, 0, 0},
        new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        new int[]{0, 1, 0, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 0, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 0, 1, 0, 0},
        new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 0, 0, 0, 1, 0, 0, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 1, 0, 0, 0},
        new int[]{0, 0, 0, 1, 0, 1, 0, 0, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        };
    }

    private int[][] getMatrixGameOver() {

        return new int[][]{new int[]{0, 1, 1, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 0, 1, 0, 0},
        new int[]{0, 0, 0, 1, 0, 1, 0, 1, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        new int[]{0, 0, 1, 0, 0, 1, 0, 1, 0, 0},
        new int[]{0, 1, 0, 1, 0, 1, 0, 1, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 0, 1, 0, 0},
        new int[]{0, 1, 0, 1, 0, 0, 1, 0, 0, 0},
        new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        new int[]{0, 1, 0, 1, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 0, 0, 0, 0},
        new int[]{0, 1, 0, 1, 0, 1, 1, 0, 0, 0},
        new int[]{0, 1, 0, 1, 0, 1, 0, 0, 0, 0},
        new int[]{0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 1, 1, 0, 0, 0, 0, 0, 0},
        new int[]{0, 1, 0, 0, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 1, 0, 0, 1, 1, 1, 0, 0},
        new int[]{0, 1, 0, 0, 0, 1, 1, 0, 0, 0},
        new int[]{0, 1, 1, 1, 0, 1, 0, 1, 0, 0}
        };
    }

    private int[][] getMatrixGameRecord() {
        return new int[][]{new int[]{1, 1, 1, 0, 1, 1, 1, 0, 0, 0},
        new int[]{1, 1, 1, 0, 1, 1, 1, 0, 0, 0},
        new int[]{0, 0, 1, 0, 1, 1, 0, 0, 0, 0},
        new int[]{1, 1, 1, 0, 1, 0, 1, 0, 0, 0},
        new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        new int[]{0, 1, 0, 0, 1, 1, 1, 0, 0, 0},
        new int[]{1, 0, 1, 0, 1, 0, 0, 0, 0, 0},
        new int[]{1, 1, 1, 0, 1, 1, 0, 0, 0, 0},
        new int[]{1, 0, 1, 0, 1, 0, 0, 0, 0, 0},
        new int[]{0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
        new int[]{1, 0, 1, 0, 0, 0, 0, 0, 0, 0},
        new int[]{1, 1, 1, 0, 1, 1, 1, 0, 0, 0},
        new int[]{1, 0, 1, 0, 1, 0, 0, 0, 0, 0},
        new int[]{1, 0, 1, 0, 1, 0, 0, 0, 0, 0},
        new int[]{0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
        new int[]{1, 1, 1, 0, 0, 0, 0, 1, 1, 1},
        new int[]{1, 0, 0, 0, 1, 1, 1, 1, 0, 1},
        new int[]{1, 1, 0, 0, 1, 0, 1, 1, 1, 0},
        new int[]{1, 0, 0, 0, 1, 0, 1, 1, 0, 1},
        new int[]{1, 1, 1, 0, 1, 1, 1, 1, 0, 1}
        };
    }

    //eventos de la barra de herramientas
    private void HelpActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void PauseActionPerformed(java.awt.event.ActionEvent evt) {

        //poner juego en pausa
        TogglePause();
    }

    private void NewGameActionPerformed(java.awt.event.ActionEvent evt) {
        NewGame();
    }

    private void RankingActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:        
        Show_Ranquin();
    }

    private void ExitActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
        int result = JOptionPane.showConfirmDialog(this, "Are you sure to want to exit??", "Salir", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            System.exit(0);
        }
    }

    private void SHelpActionPerformed(java.awt.event.ActionEvent evt) {

        if (game_status == EGameStatus.Playing) {
            TogglePause();
        }
        try {
            Runtime.getRuntime().exec("Ayuda.bat");
        } catch (IOException e1) {
        }
    }

}
