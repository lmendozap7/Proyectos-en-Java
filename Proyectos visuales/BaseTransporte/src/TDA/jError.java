package TDA;

public class jError extends Exception
{
  protected String Mensaje;
  
  public jError(String m)
  {
      this.Mensaje = m;
  }
  public String GMensaje()
  {
      return this.Mensaje;
  }
}
