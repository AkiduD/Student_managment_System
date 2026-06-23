/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Code;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class DBconnection {
    public static Connection connect(){
        Connection conn=null;
        String SUrl, SUser, SPass;
        SUrl = "Jdbc:MySQL://localhost:3306/horizoncampus_db";
        SUser="root";
        SPass= "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn=DriverManager.getConnection(SUrl, SUser, SPass);
           // JOptionPane.showConfirmDialog(null, "Connection Fail");
        }catch(Exception e){
            JOptionPane.showConfirmDialog(null, "Connection Fail");
 
        }
    return conn;
    
}
    
}
