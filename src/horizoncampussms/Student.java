package horizoncampussms;

import Code.DBconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Student {

    Connection con = DBconnection.connect();
    PreparedStatement ps;

    //get table max raw
    public int getMax() {
        int std_ID = 0;
        Statement st;
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("select max(std_ID) from student");
            while (rs.next()) {
                std_ID = rs.getInt(1);
            }

        } catch (SQLException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }
        return std_ID + 1;
    }

    //insert data into student table
    public void insert(int std_ID, String std_fname, String rn_num, String faculty, String course, String y_o_s, String date_of_adm, String c_num) {
        String sql = "insert into student values(?,?,?,?,?,?,?,?)";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, std_ID);
            ps.setString(2, std_fname);
            ps.setString(3, rn_num);
            ps.setString(4, faculty);
            ps.setString(5, course);
            ps.setString(6, y_o_s);
            ps.setString(7, date_of_adm);
            ps.setString(8, c_num);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "New student added successfully");
            }

        } catch (SQLException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    //check student Register number is already exits
    public boolean isRNumExits(String rn_num) {
        try {
            ps = con.prepareStatement("Select * from student where rn_num = ?");
            ps.setString(1, rn_num);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public boolean isIDExits(int std_ID) {
        try {
            ps = con.prepareStatement("Select * from student where std_ID = ?");
            ps.setInt(1, std_ID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public boolean isPnExits(String c_num) {
        try {
            ps = con.prepareStatement("Select * from student where c_num = ?");
            ps.setString(1, c_num);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //get all the student values from database to student tablte
    public void getStudentValue(JTable table, String searchValue) {
        String sql = "select * from student where concat(std_ID, std_fname,rn_num, faculty, "
                + "course, y_o_s, c_num, date_of_adm)like ? order by std_ID desc";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + searchValue + "%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[8];
                row[0] = rs.getInt(1);
                row[1] = rs.getString(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                row[6] = rs.getString(7);
                row[7] = rs.getString(8);
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
     

    //update student value
    public void update(int std_ID, String std_fname, String rn_num, String faculty,
            String course, String y_o_s, String date_of_adm, String c_num) {

        String sql = "update student set std_fname=?, rn_num=? , faculty=?, course=?, y_o_s=?, date_of_adm=?,c_num=? where std_ID=? ";
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, std_fname);
            ps.setString(2, rn_num);
            ps.setString(3, faculty);
            ps.setString(4, course);
            ps.setString(5, y_o_s);
            ps.setString(6, date_of_adm);
            ps.setString(7, c_num);
            ps.setInt(8, std_ID);
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Student data update successfully");
            }

        } catch (SQLException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    //student data delete
    public void delete(int std_ID) {
        int yesOrNo = JOptionPane.showConfirmDialog(null,
                "course and score records will also be deleted", "Student Delete", JOptionPane.OK_CANCEL_OPTION, 0);
        if (yesOrNo == JOptionPane.OK_OPTION) {
            try {
                ps = con.prepareStatement("Delete from student where std_ID=?");
                ps.setInt(1, std_ID);
                if (ps.executeUpdate() > 0);
                JOptionPane.showMessageDialog(null, "Student deleted successfully");

            } catch (SQLException ex) {
                Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
            }

        }

    }

    
}
