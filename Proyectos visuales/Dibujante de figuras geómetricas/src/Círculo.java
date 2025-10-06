public class Círculo extends Figura {

    private int radio;     	 

    public Círculo(int x, int y, int r){
	super(x,y);
	radio = r;
    }
    
    public int getRadio(){
        return radio;
    }

    @Override
    public double calcularArea(){ 
	return Math.PI * Math.pow(radio, 2);
    }

    @Override
    public double calcularPerimetro(){
	return 2 * Math.PI * radio;
    }
}
