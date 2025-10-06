package pkgGameClass;

import java.awt.Color;

public  class Piece {
	protected int x;
	protected int y;	
	protected boolean[][] matriz;
        protected Color color;        
        
	public Piece() {            
            x = 0;
            y = 3;            
            matriz = new boolean[4][4];                
	}	
        
	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}        

	public boolean[][] getMatriz() {
            return matriz;
        }                
        
        public int getTop(){     //retorna la posicion de la fila dentro de la matriz 4x4, donde comienza a pintar la figura de arriba hacia abajo       
            for(int i=0; i<4; i++) // i mantiene la fila, comenzando en la primera
                for(int j=0; j<4; j++) // j rota columnas, comenzando en la primera
                    if(matriz[i][j])
                        return i;  //posicion de la primera fila, donde hay un true, comienza pieza                                           
            return -1;
        }
        
        public int getBottom(){ //retorna la posicion de la fila dentro de la matriz 4x4, donde comienza a pintar la figura de abajo hacia arriba
            for(int i=3; i>=0; i--) // i mantiene la fila, comenzando abajo
                for(int j=0; j<4; j++) // j rota las columnas, comenzando primera
                    if(matriz[i][j])
                        return i;
            return -1;
        }
        
        public int getLeft(){ //retorna la posicion de la columna dentro de la matriz 4x4, donde comienza a pintar la figura de izquierda a derecha
            
            for(int i=0; i<4; i++)  // i mantiene columna              
                for(int j=0; j<4; j++) // j rota filas
                    if(matriz[j][i])
                        return i;
            return -1;
        }
        
        public int getRight(){ //retorna la posicion de la columna dentro de la matriz 4x4, donde comienza a pintar la figura de derecha a izquierda
            for(int i=3; i>=0; i--) // i mantiene columna, comenzando en la ultima                
                for(int j=0; j<4; j++) //j rota las filas, comenzando en la primera
                    if(matriz[j][i])
                        return i; // retorna pos columna, primera de derecha a izquierda
            return -1; //valor absurdo
        }                        

        public Color getColor() {
        return color;
    }

        public void setColor(Color color) {
        this.color = color;
    }
        
        public void TurnRight(){
            
            boolean[][] mAux = new boolean[4][4]; //matriz auxiliar
            
            for(int fil=0; fil<4; fil++)
                for(int col=0; col<4; col++)
                    mAux[col][3-fil] = matriz[fil][col];
            
            matriz = mAux;            
        }
        
        public void TurnLeft(){            
            
            boolean[][] mAux = new boolean[4][4]; //matriz auxiliar
            
            for(int fil=0; fil<4; fil++)
                for(int col=0; col<4; col++)
                    mAux[3-col][fil] = matriz[fil][col];
            
            matriz = mAux;                       
        }        

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setMatriz(boolean[][] matriz) {
            this.matriz = matriz;
        }        
}
