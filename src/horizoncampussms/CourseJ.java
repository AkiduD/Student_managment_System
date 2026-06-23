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

public class CourseJ {

    Connection con = DBconnection.connect();
    PreparedStatement ps;

    //get table max row
    public int getMax() {
        int num = 0;
        Statement st;
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("select max(num) from course");
            while (rs.next()) {
                num = rs.getInt(1);
            }

        } catch (SQLException ex) {
            Logger.getLogger(CourseJ.class.getName()).log(Level.SEVERE, null, ex);
        }
        return num + 1;
    }
//std_ID std_fname rn_num faculty course y_o_s date_of_adm c_num

    public boolean getDetails(int Id) {
        try {
            String sql = "SELECT * FROM student WHERE std_ID=?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, Id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Main.C_sId_box.setText(String.valueOf(rs.getInt(1)));
                Main.C_std_fname_box.setText(rs.getString(2));
                Main.C_RN_Box.setText(rs.getString(3));
                Main.C_Faculty_box.setText(rs.getString(4));
                Main.C_Degree_box.setText(rs.getString(5));
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Student Id does not exist");
            }
        } catch (SQLException ex) {
            Logger.getLogger(CourseJ.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public int countSemester(int Id) {
        int total = 0;
        try {
            String sql = "SELECT COUNT(*) AS total FROM course WHERE std_id = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, Id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                total = rs.getInt(1);
            }

            if (total == 6) {
                JOptionPane.showMessageDialog(null, "This student has completed all the courses.");
                return -1;
            }
        } catch (SQLException ex) {
            Logger.getLogger(CourseJ.class.getName()).log(Level.SEVERE, null, ex);
        }
        return total;
    }

    //Check whether the student has already taken this semester or not
    public boolean isSemesterExits(int sId, int semster) {
        try {
            ps = con.prepareStatement("Select * from course where std_id = ? and semester=?");
            ps.setInt(1, sId);
            ps.setInt(2, semster);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(CourseJ.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //Check whether the student has already taken this Course or not
    public boolean isCourseExits(int Id, String CourseNo, String course) {
        String sql = "Select * from course where std_id = ? and " + CourseNo + "=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, Id);
            ps.setString(2, course);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(CourseJ.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //Insert data into Course table
    public void insert(int num, int std_ID, String std_fname, String rn_num, String faculty,
            String deg, int Semester, String Module1, String Module2, String Module3, String Module4) {
        String sql = "insert into course values(?,?,?,?,?,?,?,?,?,?,? )";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, num);
            ps.setInt(2, std_ID);
            ps.setString(3, std_fname);
            ps.setString(4, rn_num);
            ps.setString(5, faculty);
            ps.setString(6, deg);
            ps.setInt(7, Semester);
            ps.setString(8, Module1);
            ps.setString(9, Module2);
            ps.setString(10, Module3);
            ps.setString(11, Module4);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Course added successfully");
            }

        } catch (SQLException ex) {
            Logger.getLogger(CourseJ.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
    
    //get all the Course values from database to Course tablte
    //num ,std_id, std_name , std_rn_num  , faculty , degree , semester , Module1 , Module2 , Module3 , Module4
    public void getCourseValue(JTable table, String searchValue) {
        String sql = "select * from course where concat(num ,std_id, std_name , std_rn_num  , "
                + "faculty , degree , semester , Module1 , Module2 , Module3 , Module4)like ? order by num desc";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + searchValue + "%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[11];
                row[0] = rs.getInt(1);
                row[1] = rs.getInt(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                row[6] = rs.getInt(7);
                row[7] = rs.getString(8);
                row[8] = rs.getString(9);
                row[9] = rs.getString(10);
                row[10] = rs.getString(11); 
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CourseJ.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void getCourseIDValue(JTable table, String searchValue) {
        String sql = "select * from course where std_id like ? order by num desc";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + searchValue + "%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[11];
                row[0] = rs.getInt(1);
                row[1] = rs.getInt(2);
                row[2] = rs.getString(3);
                row[3] = rs.getString(4);
                row[4] = rs.getString(5);
                row[5] = rs.getString(6);
                row[6] = rs.getInt(7);
                row[7] = rs.getString(8);
                row[8] = rs.getString(9);
                row[9] = rs.getString(10);
                row[10] = rs.getString(11); 
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CourseJ.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
