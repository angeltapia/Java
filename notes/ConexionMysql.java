package pe.com.crediventbasic.model.repository.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import pe.com.crediventbasic.util.Constantes;

/**
 *
 * @author AngeL
 */
public class ConexionMysql implements Constantes{
    
    private static ConexionMysql instanciaUnica;

    private ConexionMysql() {
    }
    
    public static ConexionMysql getInstancia(){
        if(instanciaUnica == null){
            instanciaUnica = new ConexionMysql();
        }
        
        return instanciaUnica;
                    
    }
    
    public Connection  getConexion(){
        Connection cnx = null;
        try {
            Class.forName(MYSQL_DRIVER).newInstance();            
            cnx = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
            
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println(e.getMessage());
        } catch (InstantiationException | IllegalAccessException ex) {
            System.err.println(ex.getMessage());
        }
        
        return cnx;

    }
            
    
    
    
}
