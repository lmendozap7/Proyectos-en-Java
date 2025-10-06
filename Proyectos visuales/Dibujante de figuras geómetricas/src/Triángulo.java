public class Triángulo extends Figura {
    
    private int x2;
    private int y2; 
    private int x3;
    private int y3;

    public Triángulo(int x1, int y1, int x2, int y2, int x3, int y3){
	super(x1,y1);
	this.x2 = x2;
	this.y2 = y2;
	this.x3 = x3;
	this.y3 = y3;
}

    public int get_X2(){
        return x2;
    }
    
    public int get_Y2(){
        return y2;
    }
    
    public int get_X3(){
        return x3;
    }
    
    public int get_Y3(){
        return y3;
    }
    
    @Override
    public double calcularArea(){ 
	double p = calcularPerimetro() / 2;
        double a = distancia(x1, y1, x2, y2);
  	double b = distancia(x2, y2, x3, y3);
  	double c = distancia(x3, y3, x1, y1);

	return Math.sqrt( p * (p - a) * (p - b) * (p - c) );
}

    @Override
    public double calcularPerimetro(){
	double a = distancia(x1, y1, x2, y2);
  	double b = distancia(x2, y2, x3, y3);
  	double c = distancia(x3, y3, x1, y1);
	
        return a + b + c;
}
}