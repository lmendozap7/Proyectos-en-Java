package TDA;

import java.io.Serializable;

public class jListaSE<T> implements Serializable{
    protected jNodoSE<T> Cabeza;
    
    public jListaSE()
    {
      Cabeza = null;
    }

    public boolean EsVacia()
    {
      return Cabeza == null;
    }

    public int Longitud()
    {
      if(EsVacia())
        return 0;
      int cont = 1;
      jNodoSE<T> cursor = Cabeza;
      while(cursor.GSiguiente() != null)
      {
        cursor = cursor.GSiguiente();
        cont++;
      }
      return cont;
    }

    public void Adicionar(T x)
    {
      jNodoSE<T> adc = new jNodoSE<T>(x , null);
      if(EsVacia())
        Cabeza = adc;
      else
      {
        jNodoSE<T> cursor = Cabeza;
        while(cursor.GSiguiente() != null)
          cursor = cursor.GSiguiente();
        cursor.SSiguiente(adc);
      }
    }

    public void Insertar(T x , int pos) throws jError
    {
      if(pos < 1)
        throw new jError(" posicion no válida ");
      if(pos == 1)
      {
        jNodoSE<T> ins = new jNodoSE<T>(x , Cabeza);
        Cabeza = ins;
      }
      else if(EsVacia())
        throw new jError(" posicion no válida ");
      else
      {
        int cont = 1;
        jNodoSE<T> cursor = Cabeza;
        while(cursor.GSiguiente() != null && cont < pos - 1)
        {
          cursor = cursor.GSiguiente();
          cont++;
        }
        if(cont < pos - 1)
          throw new jError(" posicion no válida ");
        jNodoSE<T> ins = new jNodoSE<T>(x , cursor.GSiguiente());
        cursor.SSiguiente(ins);
      }
    }

    public T Obtener(int pos) throws jError
    {
      if(pos < 1 || EsVacia())
        throw new jError(" posicion no válida ");
      int cont = 1;
      jNodoSE<T> cursor = Cabeza;
      while(cursor.GSiguiente() != null && cont < pos)
      {
        cursor = cursor.GSiguiente();
        cont++;
      }
      if(cont < pos)
        throw new jError(" posicion no válida ");
      return cursor.GDato();
    }

    public void Eliminar(int pos) throws jError
    {
      if(pos < 1 || EsVacia())
        throw new jError(" posicion no válida ");
      jNodoSE<T> cursor = Cabeza;
      if(pos == 1)
      {
        Cabeza = Cabeza.GSiguiente();
      }
      else
      {
        int cont = 1;
        while(cursor.GSiguiente() != null && cont < pos - 1)
        {
          cursor = cursor.GSiguiente();
          cont++;
        }
        if(cont < pos - 1 || cursor.GSiguiente() == null)
          throw new jError(" posicion no válida ");
        cursor.SSiguiente(cursor.GSiguiente().GSiguiente());
      }
    }

    public int Buscar(T x) throws jError
    {
            if (EsVacia()) 
                return -1;
            
            for (int i = 1; i <= this.Longitud(); i++) 
                if (this.Obtener(i).equals(x))
                    return i;
            return -1;
    }    
}
