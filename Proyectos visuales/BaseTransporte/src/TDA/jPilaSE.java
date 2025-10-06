package TDA;

import java.io.Serializable;

public class jPilaSE<T> implements Serializable
{
    protected jNodoSE<T> Tope;

    public jPilaSE()
    {
      Tope = null;
    }

    public void Push(T x)
    {
      jNodoSE<T> adc = new jNodoSE<T>(x , Tope);
      Tope = adc;
    }

    public T Top()
    {
      return Tope.GDato();
    }

    public T Pop() throws jError
    {
      if(IsEmpty())
        throw new jError(" pila vacia ");
      T dev = Tope.GDato();
      Tope = Tope.GSiguiente();
      return dev;
    }

    public boolean IsEmpty()
    {
      return Tope == null;
    }

}
