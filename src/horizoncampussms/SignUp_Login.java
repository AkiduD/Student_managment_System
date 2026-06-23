package horizoncampussms;

import Code.DBconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;


public class SignUp_Login {
     Connection con = DBconnection.connect();
    PreparedStatement ps;
    private JTabbedPane myTabbedPane;
    
    public int getMax() {
        int id = 0;
        Statement st;
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("select max(id) from user");
            while (rs.next()) {
                id = rs.getInt(1);
            }

        } catch (SQLException ex) {
            Logger.getLogger(SignUp_Login.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id + 1;
    }
    
     //insert data into user table
    public void insert(int ID, String email, String Uname, String role, String pass) {
        String sql = "insert into user values(?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, ID);
            ps.setString(2, email);
            ps.setString(3, Uname);
            ps.setString(4, role);
            ps.setString(5, pass);
             
            
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Account has been created successfully!");
            }

        } catch (SQLException ex) {
            Logger.getLogger(SignUp_Login.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
    public JTabbedPane getTabbedPane() {
    return this.myTabbedPane;
}

public String login(String email, String pass, JTabbedPane tabPane) {
    String sql = "SELECT * FROM user WHERE S_uname = ? AND s_pass = ?";
    String role = null;
    try {
        ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, pass);
        ResultSet rs = ps.executeQuery();
        
     if (rs.next()) {
              role = rs.getString("Role");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return role;
    }
public String authenticateUser(String email, String pass) {
    String sql = "SELECT * FROM user WHERE S_uname = ? AND s_pass = ?";
    String role = null;
    try {
        ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, pass);
        ResultSet rs = ps.executeQuery();
        
     if (rs.next()) {
              role = rs.getString("Role");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return role;
    }
public boolean isunameExists(String Uname) {
        try {
            ps = con.prepareStatement("Select * from user where S_uname = ?");
            ps.setString(1, Uname);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(StudentProfile.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
}
