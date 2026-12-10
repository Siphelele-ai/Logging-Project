/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connection_package;

//SQL import
import java.sql.*;
import java.util.*;
import java.io.*;
/**
 *
 * @author RSS - Siphelele
 */
public class Connection_Class {
    
    /*
    This connection class will speak to the Mysql relational database.
    1.To retrieve and submit client data from to the database.
    2.Working with SQL Driver class
    3.The connection should be retuned
    */

    public Connection getConnection() throws IOException, ClassNotFoundException, SQLException{
        
    
    //Properties object
    Properties pr = new Properties();
    
    //read properties inside a file
    InputStream in = Connection_Class.class.getClassLoader().getResourceAsStream("Security_File.properties");
    pr.load(in);
    //get the properties
    String url = pr.getProperty("db.url");
    String username = pr.getProperty("db.username");
    String password = pr.getProperty("db.password");
    
    
    //register a driver
    Class.forName("com.mysql.cj.jdbc.Driver");
    
    Connection conn = DriverManager.getConnection(url, username, password);
    
    return conn;
    
    }
    
}
