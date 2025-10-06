public class Rectángulo extends Figura {
    
    private int x2;
    private int y2;

    public Rectángulo(int x1, int y1, int x2, int y2){
        super(x1,y1);
        this.x2 = x2;
        this.y2 = y2;
    }
    
    @Override
    public double calcularArea(){ 
        return Figura.distancia(x1,y1,x2,y1) * Figura.distancia(x2,y1,x2,y2);
    }
    
    @Override
    public double calcularPerimetro(){
        return 2 * (Figura.distancia(x1,y1,x2,y1) + Figura.distancia(x2,y1,x2,y2));
    }
}