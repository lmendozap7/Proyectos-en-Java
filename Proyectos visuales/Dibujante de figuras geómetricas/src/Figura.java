public abstract class Figura { 

    protected int x1;
    protected int y1; 

    public Figura(int x1, int y1){
        this.x1 = x1;
        this.y1 = y1;
    }
    
    public int get_X1(){
        return x1;
    }
    
    public int get_Y1(){
        return y1;
    }
    
    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    public static double distancia(int x1, int y1, int x2, int y2){
        return Math.sqrt( Math.pow(x2-x1,2) + Math.pow(y2-y1,2) );
    }

}
