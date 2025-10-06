/*
 * Juego.java
 *
 * Created on 27 de enero de 2008, 13:12
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tablero;

import java.awt.Point;
import java.util.LinkedList;


/**
 *
 * @author debian
 */
public class Juego {
   private final int constante = 9;
   
   public LinkedList<Point> Camino(int[][] juego,Point inicio, Point fin){
        LinkedList<Point> recorrido = new LinkedList();
        Integer[][] tmp = new Integer[constante][constante];
        for(int i = 0; i < constante ; i++){
            for(int j = 0; j < constante ; j++){
               if(juego[i][j] == 0)
                     tmp[i][j] = 0;
            }
        }
        tmp[inicio.x][inicio.y] = 0;
       LinkedList<Point> PilaCola = new LinkedList();
       LinkedList<Point> puestos = new LinkedList();
       puestos.addLast(inicio);
       PilaCola.addLast(inicio);
       LinkedList<Point> temporal = new LinkedList();
       Point este ;
       while(!PilaCola.isEmpty()){
           este = PilaCola.remove();
           temporal = PosiblesJugadas(este,tmp);
           if(!temporal.isEmpty()){
            for (Point elem : temporal) {
                 if(!puestos.contains(elem)){
                     tmp[elem.x][elem.y] = tmp[este.x][este.y] + 1;
                    PilaCola.add(elem);
                  }
             }    
           }
       }
       if(tmp[fin.x][fin.y] != 0){
          Point var = new Point();
           var.setLocation(fin.x, fin.y);
           while(var.x != inicio.x || var.y != inicio.y){
               var = Recorrido(tmp,var);
               recorrido.addLast(var);
           }
       }
       else
           return null;
       LinkedList<Point> result = new LinkedList();
       while(!recorrido.isEmpty())
           result.add(recorrido.removeLast());
       result.add(fin);
       return result;
        
    }
    
    private LinkedList<Point> PosiblesJugadas(Point pos, Integer[][] tmp){
        LinkedList<Point> posibles = new LinkedList();
        //Si podemos juegar una posicion arriba
        if(pos.x - 1 >= 0 && tmp[pos.x - 1][pos.y] != null && tmp[pos.x - 1][pos.y] == 0){
            Point pos1 = new Point();
            pos1.setLocation(pos.x - 1,pos.y);
            posibles.addLast(pos1);
        }
        //Si podemos jugar a la derecha
        if(pos.y + 1 < constante  && tmp[pos.x][pos.y + 1] != null && tmp[pos.x][pos.y + 1] == 0){
            Point pos1 = new Point();
            pos1.setLocation(pos.x,pos.y + 1);
            posibles.addLast(pos1);
        }
        //Si podemos jugar hacia abajo
        if(pos.x + 1 < constante && tmp[pos.x + 1][pos.y] != null && tmp[pos.x + 1][pos.y] == 0){
            Point pos1 = new Point();
            pos1.setLocation(pos.x + 1,pos.y);
            posibles.addLast(pos1);
        }
        //si podemos Jugar hacia la izquierda
        if(pos.y - 1 >= 0 && tmp[pos.x][pos.y - 1] != null && tmp[pos.x][pos.y - 1] == 0){
            Point pos1 = new Point();
            pos1.setLocation(pos.x,pos.y - 1);
            posibles.addLast(pos1);
        }
        return posibles;
        
    }
    
    private Point Recorrido(Integer[][] tmp, Point pos){
        Point punto = new Point();
        if(pos.x - 1 >= 0 && tmp[pos.x - 1][pos.y] != null && tmp[pos.x - 1][pos.y] == tmp[pos.x][pos.y] - 1){
            punto = new Point();
            punto.setLocation(pos.x - 1,pos.y);
        }
        else if(pos.y + 1 < constante && tmp[pos.x][pos.y + 1] != null && tmp[pos.x][pos.y + 1] == tmp[pos.x][pos.y] - 1){
            punto = new Point();
            punto.setLocation(pos.x,pos.y + 1);
        }
        else if(pos.x + 1 < constante &&  tmp[pos.x + 1][pos.y] != null && tmp[pos.x + 1][pos.y] == tmp[pos.x][pos.y] - 1){
            punto = new Point();
            punto.setLocation(pos.x + 1,pos.y);
        }
        else if(pos.y - 1 >= 0 && tmp[pos.x][pos.y - 1] != null && tmp[pos.x][pos.y - 1] == tmp[pos.x][pos.y] - 1){
            punto = new Point();
            punto.setLocation(pos.x ,pos.y - 1);
        }
        return punto;
    }
    
    public LinkedList<Point> Explotar(int[][] juego, Point inicio ){
        LinkedList<Point> lista = new LinkedList();
         lista = Horizontal(juego,lista,inicio);
         lista = Vertical(juego,lista,inicio);
         lista = Vertical1(juego,lista,inicio);
         lista = Vertical2(juego, lista, inicio);
        return lista;
    }
    
    private LinkedList<Point> Horizontal(int[][] juego,LinkedList<Point> lista, Point inicio){
        int contarDerecho = 0, contarIzquierdo = 0;
        int i = inicio.x;
        for(int j = inicio.y; j < 9; j++){
            if(juego[i][j] != 0 && juego[i][j] == juego[i][inicio.y])
                contarDerecho ++;
            else break;
        }
           for(int j = inicio.y - 1; j >= 0; j--){
            if(juego[i][j] != 0 && juego[i][j] == juego[i][inicio.y])
                contarIzquierdo ++;
            else break;
           }
        int result = contarDerecho + contarIzquierdo;
        if(result >= 5){
            int init = contarIzquierdo - inicio.y;
            if(init < 0)
                init *= -1;
            
           for(int k = 0; k < result; k++)
               lista.add(new Point(i,k + init));
        }
        return lista;
    }
    
    public LinkedList<Point> Vertical(int[][] juego, LinkedList<Point> lista, Point inicio){
        int contarArriba = 0, contarAbajo = 0;
        int j = inicio.y;
        for(int i = inicio.x; i < 9; i++){
            if(juego[i][j] != 0 && juego[i][j] == juego[inicio.x][j])
                contarAbajo ++;
            else break;
        }
           for(int i = inicio.x - 1; i >= 0; i--){
            if(juego[i][j] != 0 && juego[i][j] == juego[inicio.x][j])
                contarArriba ++;
            else break;
           }
        int result = contarArriba + contarAbajo;
        if(result >= 5){
            int init = contarArriba - inicio.x;
            if(init < 0)
                init *= -1;
            
           for(int k = 0; k < result; k++)
               lista.add(new Point(k + init,j));
        }
        return lista;
    }
    
    public LinkedList<Point> Vertical1(int[][] juego, LinkedList<Point> lista, Point inicio){
        int contarIzquierda = 0, contarDercha = 0;
        int posx = inicio.x, posy = inicio.y;
        while(posx < 9 && posy < 9){
            if(juego[posx][posy] != 0 && juego[posx][posy] == juego[inicio.x][inicio.y])
                    contarDercha++;
              else break;
            ++posx;
           ++posy;
        }
        posx = inicio.x - 1; posy = inicio.y - 1;
          while(posx >= 0 && posy >= 0){
            if(juego[posx][posy] != 0 && juego[posx][posy] == juego[inicio.x][inicio.y])
                contarIzquierda ++;
            else break;
            --posx;
            --posy;
          }
        int result = contarDercha + contarIzquierda;
        if(result >= 5){
            int initx = contarIzquierda - inicio.x;
            int inity = contarIzquierda - inicio.y;
             if(inity < 0)
                inity *= -1;
            if(initx < 0)
                initx *= -1;
            
           for(int k = 0; k < result; k++)
               lista.add(new Point(initx + k, inity + k));
        }
        return lista;
    }
    
     public LinkedList<Point> Vertical2(int[][] juego, LinkedList<Point> lista, Point inicio){
        int contarIzquierda = 0, contarDercha = 0;
        int posx = inicio.x, posy = inicio.y;
        while(posx < 9 && posy >= 0){
            if(juego[posx][posy] != 0 && juego[posx][posy] == juego[inicio.x][inicio.y])
                    contarIzquierda++;
              else break;
            ++posx;
           --posy;
        }
        posx = inicio.x - 1; posy = inicio.y + 1;
          while(posx >= 0 && posy < 9){
            if(juego[posx][posy] != 0 && juego[posx][posy] == juego[inicio.x][inicio.y])
                contarDercha ++;
            else break;
            --posx;
            ++posy;
          }
        int result = contarDercha + contarIzquierda;
        if(result >= 5){
            int initx = contarDercha - inicio.x;
            int inity = contarDercha + inicio.y;
             if(inity < 0)
                inity *= -1;
            if(initx < 0)
                initx *= -1;
            
           for(int k = 0; k < result; k++)
               lista.add(new Point(initx + k, inity - k));
        }
        return lista;
    }
    
}
