/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BaseData;
import java.sql.*;

public class Conexion {
    Connection con=null;
    public Connection Conexion() {
try{
   Class.forName("com.mysql.jdbc.Driver" );
   con=DriverManager.getConnection("jdbc:mysql//localhost/elydenn","root","root");
}catch(ClassNotFoundException  | SQLException e){
}return con;
                                  }
    public void cerrarConexion(Connection con){
    try{
        con.close();
        }catch(SQLException e){
                              }
    }

}
