public class Dibujante {
    
    private int cantReal;
    private int maximo;
    private Figura[] arrFigura;
        
    
    /** Creates a new instance of Dibujante */
    public Dibujante() {
        
        cantReal=0;
        maximo=5;
        arrFigura = new Figura[maximo];
    }
    
    public void Adicionar(Figura f){
    
        if(cantReal == maximo){
          maximo+=5;
          Figura[] arrAuxFigura =  new Figura[maximo];
            System.arraycopy(arrFigura, 0, arrAuxFigura, 0, cantReal);
          arrFigura =  arrAuxFigura;
        }
        arrFigura[cantReal++]=f;
    }
    
    public double AreaCirculo() {
         
        double suma=0;
        for(int i=0; i<cantReal; i++)
            if(arrFigura[i] instanceof Círculo)
                suma=+arrFigura[i].calcularArea();
        
        return suma;
    }
    
    public int CantReal(){
       return cantReal;
    }
    
}
