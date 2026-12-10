/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.jsp_project.resources;

import connection_package.Connection_Class;
import java.util.*;
import java.sql.*;
import java.io.*;
/**
 *
 * @author RSS - Siphelele
 */

public class Test_Class {

    
    public static void main(String[] args) {
        
        //object of class connection
        Connection_Class c = new Connection_Class();
        
        try(Connection conn = c.getConnection()){
            System.out.println("successfuly connected.");
        }catch(SQLException|IOException|ClassNotFoundException e){
            e.printStackTrace();
        }
        
        
    }
    
}
