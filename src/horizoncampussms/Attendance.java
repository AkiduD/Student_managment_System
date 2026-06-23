package horizoncampussms;

import Code.DBconnection;
import INF.Main;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Attendance {

    Connection con = DBconnection.connect();
    PreparedStatement ps;

    //get table max row
    public int getMax() {
        int num = 0;
        Statement st;
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("select max(num) from attendance");
            while (rs.next()) {
                num = rs.getInt(1);
            }

        } catch (SQLException ex) {
            Logger.getLogger(Attendance.class.getName()).log(Level.SEVERE, null, ex);
        }
        return num + 1;
    }

    public boolean getDetails(int Id, int semNo) {
        try {
            String sql = "SELECT * FROM course WHERE std_id=? and semester= ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, Id);
            ps.setInt(2, semNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Main.Att_std_id_box.setText(String.valueOf(rs.getInt(2)));
                Main.Att_std_name_box.setText(rs.getString(3));
                Main.Att_rn_box.setText(String.valueOf(rs.getString(4)));
                Main.Att_Semester_box.setText(String.valueOf(rs.getString(7)));
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Student Id does not exist");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Attendance.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    //check Attendance id already exists

    public boolean isAidExits(int num) {
        try {
            ps = con.prepareStatement("Select * from attendance where num = ?");
            ps.setInt(1, num);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Attendance.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //check whether the student id or semster number exists or not
    public boolean isAttSidSemNoExits(int sid, String date) {
        try {
            ps = con.prepareStatement("Select * from attendance where std_id = ? and date=?");
            ps.setInt(1, sid);
            ps.setString(2,date);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Attendance.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    //instrt marks into marks table 

    public void insert(int num, int std_ID, String std_fname, String rn_num, int Semester, String modnum, String Date, String Attend) {
        String sql = "insert into attendance values(?,?,?,?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, num);
            ps.setInt(2, std_ID);
            ps.setString(3, std_fname);
            ps.setString(4, rn_num);
            ps.setInt(5, Semester);
            ps.setString(6, modnum);
            ps.setString(7, Date);
            ps.setString(8, Attend);
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Attendance added successfully");
            }

        } catch (SQLException ex) {
            Logger.getLogger(Attendance.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
    //get all the Attendance values from database to Attendance tablte
    public void getAttenValue(JTable table, String searchValue) {
        String sql = "select * from attendance where concat(num, std_id, std_name, std_rn_num, semester, Module, date, ab)"
                + "like ? order by num desc";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + searchValue + "%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[8];
                row[0] = rs.getInt(1);
                row[1] = rs.getInt(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getInt(5);
                row[5] = rs.getString(6);
                row[6] = rs.getString(7);
                row[7] = rs.getString(8);
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Attendance.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void update(int num, String modnum, String Date, String Attend) {

        String sql = "update attendance set Module=?, date=? , ab=? where num=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, modnum);
            ps.setString(2, Date);
            ps.setString(3, Attend);
            ps.setInt(4, num);
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Attendance update successfully");
            }

        } catch (SQLException ex) {
            Logger.getLogger(Attendance.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
    
}
//attendance,  num, std_id, std_name, std_rn_num, Module, date, ab	

