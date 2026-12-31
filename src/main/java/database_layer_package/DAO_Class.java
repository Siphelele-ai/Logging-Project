/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database_layer_package;
import connection_package.Connection_Class;
import java.sql.*;
import java.io.*;
import java.util.*;
import org.mindrot.jbcrypt.BCrypt;
/**
 *
 * @author RSS - Siphelele
 */
public class DAO_Class {
    
    
    /*
    This class will perform all the business operations
    1.Execute sql queries
    2.CRUD operations: create, read ,update and delete
    3.Prepared statement prevent SQL injection
    4.Connection object should be created 
    */
    
    Connection_Class connect = new Connection_Class();
    public boolean register(String name, String lastname, String email, String password){
        
        /*
        exception handling by using try with resource to prevent
        data from leaking.
        */
        try(Connection conn = connect.getConnection()){
            
            /*
            password should be hashed from the database
            */
            String hash = BCrypt.hashpw(password, BCrypt.gensalt(12));
            /*
            sql insert query to the database
            */
            String query = "INSERT INTO sign_in (username, last_name, email_adress, user_password) "
                    + "values (?, ?, ?, ?)";
            PreparedStatement pr = conn.prepareStatement(query);
            
            //store data into database
            pr.setString(1, name);
            pr.setString(2, lastname);
            pr.setString(3, email);
            pr.setString(4, hash);
            
            return pr.executeUpdate() > 0;// row it affected
            
        }catch(SQLException|ClassNotFoundException|IOException e){
            e.printStackTrace();
            return false;
        }
        
    }
    public boolean login(String email, String password){
        //open a connection
        try(Connection conn = connect.getConnection()){
        //sql query
        String query = "SELECT email_adress, user_password FROM sign_in "
                + "WHERE email_adress = ? ";
        
       //Prevent sql injection 
       try(PreparedStatement pr = conn.prepareStatement(query)){
           pr.setString(1, email);
           
           //stores the results retrieved from the database
           try(ResultSet result = pr.executeQuery()){
               if(result.next()){
                   String hash = result.getString("user_password");
                   return BCrypt.checkpw(password, hash);
               }
           }
       }
       
        }catch(SQLException|ClassNotFoundException|IOException e){
           
           e.printStackTrace();
           throw new RuntimeException("Login failed.", e);
        }
        return false;
    }
    
}
