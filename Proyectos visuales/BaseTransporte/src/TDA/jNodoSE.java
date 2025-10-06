package TDA;

import java.io.Serializable;


public class jNodoSE<T> implements Serializable
{
    protected T Dato;
    protected jNodoSE Siguiente;
    
    public jNodoSE()
    {
      Siguiente = null;
    }

    public jNodoSE(T x , jNodoSE sig)
    {
      Dato = x;
      Siguiente = sig;
    }

    public T GDato()
    {
      return  Dato;
    }

    public void SDato(T x)
    {
      Dato = x;
    }

    public jNodoSE<T> GSiguiente()
    {
      return Siguiente;
    }

    public void SSiguiente(jNodoSE<T> sig)
    {
      Siguiente = sig;
    } 
}









