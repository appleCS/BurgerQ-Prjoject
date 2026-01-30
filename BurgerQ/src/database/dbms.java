
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package database;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class dbms {
  private final static String URL = "jdbc:mysql://localhost:3306/burger_Q?useSSL=false" ; //need to  use  "?useSSL=false" for  netbeans 8 or above
  private final static String  USERNAME = "root";
  private final static String  PASSWORD = "123";
  private final static String DRIVER = "com.mysql.jdbc.Driver"; //need cj for server 8 or up
  private  static Connection  c;

private dbms(){}

public static synchronized Connection getConnection(){
    Connection c = null;
    
    try {
        if(c==null){
            Class.forName(DRIVER);
            c = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
        }
    } catch (Exception e) {
        System.out.println(e);
    }
    return c;
    
    
    
}

public static void iud(String query){
    try {
        Connection c = dbms.getConnection();
        Statement s = c.createStatement();
        s.executeUpdate(query);
    } catch (Exception e) {
        System.out.println(e);
    }
}

public static ResultSet search(String query){
    ResultSet rs = null;
    try {
        rs = getConnection().createStatement().executeQuery(query);
    } catch (Exception e) {
        System.out.println(e);
    }
    return rs;
}

}
