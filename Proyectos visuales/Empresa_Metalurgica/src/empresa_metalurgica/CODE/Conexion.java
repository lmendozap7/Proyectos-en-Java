/*   Establece la conexion a la base de datos Postgre    */
package empresa_metalurgica.CODE;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Conexion {
    private String host;
    private String puerto;
    private String basedato;
    private String urlJDBC;       // para concatenar host, puerto, basedato
    private String usuario ;
    private String contrasenna;
    private Connection conJDBC;        // tu conexion con JDBC
    private String estado;             // saber estado de la conexion
    public static Statement stmt;     // para consultar,  public y static

// constructor de la clase
public Conexion(String host, String puerto , String basedato ,String usuario, String contrasenna ) {
    this.host = host;
    this.puerto = puerto;
    this.basedato = basedato;
    this.usuario = usuario;
    this.contrasenna = contrasenna;
    this.estado = "Intentando conectar con la Base de Datos";
    // la sintaxis de la url para JDBC
    this.urlJDBC = "jdbc:postgresql://" + host + ":" + puerto + "/" + basedato ;
    // registrar el Driver JDBC , ver nota1
    try {
    Class.forName("org.postgresql.Driver").newInstance();
        } catch (Exception ex) {    // si hay error
         estado = ex.getMessage();  // lo capturo en estado
         System.out.println(estado); // imprimir por consola
        }    
     System.out.println(estado); // imprimir por consola

}

/*                       nota1
para que funcione tienes que en la ventana de Proyectos / 
clic dercho en Bibliotecas /Agregar Biblioteca / Driver JDBC PostgreSQL
*/

// metodo para conectar con JDBC devuelve String
public String conectar1()   {
    estado = "Conectado";
    try {
    // conecto con mi BD en Postgre
    conJDBC = DriverManager.getConnection(urlJDBC, usuario, contrasenna);
       stmt = conJDBC.createStatement();              // instancio el stmt
    } catch (Exception ex) {     // si hay error
    estado = ex.getMessage();    // lo capturo en estado
    System.out.println(estado);  // imprimir por consola
    }
    System.out.println(estado);  // imprimir por consola
    return estado;               // retorna String
}

// metodo para conectar con JDBC devuelve Connection
public Connection conectar2()   {
    estado = "Conectado";
    try {
    // conecto con mi BD en Postgre
    conJDBC = DriverManager.getConnection(urlJDBC, usuario, contrasenna);
       stmt = conJDBC.createStatement();              // instancio el stmt
    } catch (Exception ex) {     // si hay error
    estado = ex.getMessage();    // lo capturo en estado
    System.out.println(estado);  // imprimir por consola
    conJDBC = null;              
    return conJDBC;              // retorna null
    }
    System.out.println(estado);  // imprimir por consola
    return conJDBC;              // retorna Connection
}

// metodo para conectar con JDBC devuelve Boolean
public boolean conectar3()   {
    estado = "Conectado";
    try {
    // conecto con mi BD en Postgre
    conJDBC = DriverManager.getConnection(urlJDBC, usuario, contrasenna);
       stmt = conJDBC.createStatement();              // instancio el stmt
    } catch (Exception ex) {     // si hay error
    estado = ex.getMessage();    // lo capturo en estado
    System.out.println(estado);  // imprimir por consola
    return false;                // retorna falso
    }
    System.out.println(estado);  // imprimir por consola
    return true;                 // retorna true
}

public ResultSet execute_consulta(String a) throws SQLException{
  ResultSet rs1 = stmt.executeQuery(a);
     return rs1;
}

public ResultSet execute_vista(String a) throws SQLException{
   CallableStatement callStoreProc=getConJDBC().prepareCall("{ call "+"nombre_vista"+" }");
    ResultSet rs1 = stmt.executeQuery(a);
     return rs1;
}

public ResultSet execute_funsion() throws SQLException{
 CallableStatement callStoreProc=getConJDBC().prepareCall("{ call "+"nombre_funsion"+" }");
    ResultSet rs1 = callStoreProc.executeQuery();
     return rs1;
}

    public String getBasedato() {
        return basedato;
    }

    public void setBasedato(String basedato) {
        this.basedato = basedato;
    }

    public Connection getConJDBC() {
        return conJDBC;
    }

    public void setConJDBC(Connection conJDBC) {
        this.conJDBC = conJDBC;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getPuerto() {
        return puerto;
    }

    public void setPuerto(String puerto) {
        this.puerto = puerto;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

}
