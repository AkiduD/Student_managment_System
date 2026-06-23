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

public class Marks {

    Connection con = DBconnection.connect();
    PreparedStatement ps;

    //get table max row
    public int getMax() {
        int num = 0;
        Statement st;
        try {
            st = con.createStatement();
            ResultSet rs = st.executeQuery("select max(fnum) from marks");
            while (rs.next()) {
                num = rs.getInt(1);
            }

        } catch (SQLException ex) {
            Logger.getLogger(Marks.class.getName()).log(Level.SEVERE, null, ex);
        }
        return num + 1;
    }

    public boolean getDetails(int sid, int semesterNo) {
        try {
            String sql = "SELECT * FROM course WHERE std_id=? and semester = ?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, sid);
            ps.setInt(2, semesterNo);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Main.MS_std_id_box.setText(String.valueOf(rs.getInt(2)));
                Main.MS_std_fname_box.setText(rs.getString(3));
                Main.MS_RN_Box.setText(String.valueOf(rs.getInt(4)));
                Main.MS_semester_box.setText(String.valueOf(rs.getInt(7)));
                Main.MS_Module1_box.setText(rs.getString(8));
                Main.MS_Module2_box.setText(rs.getString(9));
                Main.MS_Module3_box.setText(rs.getString(10));
                Main.MS_Module4_box.setText(rs.getString(11));

                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Student Id or Semester  not exist");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Marks.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //check marks id already exists
    public boolean isMidExits(int num) {
        try {
            ps = con.prepareStatement("Select * from marks where fnum = ?");
            ps.setInt(1, num);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Marks.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    //check whether the student id or semster number exists or not
    public boolean isSidSemNoExits(int sid, int semNo) {
        try {
            ps = con.prepareStatement("Select * from marks where std_id = ? and semester=?");
            ps.setInt(1, sid);
            ps.setInt(2, semNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(Marks.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    //instrt marks into marks table 

    public void insert(int num, int std_ID, String std_fname, String rn_num, int Semester, String Module1, double marks1,String grade1,
            String Module2, double marks2,String grade2, String Module3, double marks3,String grade3, String Module4, double marks4,String grade4,double avg) {
        String sql = "insert into marks values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )";
        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, num);
            ps.setInt(2, std_ID);
            ps.setString(3, std_fname);
            ps.setString(4, rn_num);
            ps.setInt(5, Semester);
            ps.setString(6, Module1);
            ps.setDouble(7, marks1);
            ps.setString(8, grade1);
            ps.setString(9, Module2);
            ps.setDouble(10, marks2);
            ps.setString(11, grade2);
            ps.setString(12, Module3);
            ps.setDouble(13, marks3);
            ps.setString(14, grade3);
            ps.setString(15, Module4);
            ps.setDouble(16, marks4);
            ps.setString(17, grade4);
            ps.setDouble(18, avg);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Marks added successfully");
            }

        } catch (SQLException ex) {
            Logger.getLogger(Marks.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
//get all the Marks from database to MArks tablte
    //num ,std_id, std_name , std_rn_num  , faculty , degree , semester , Module1 , Module2 , Module3 , Module4

    public void getMarkValue(JTable table, String searchValue) {
        String sql = "select * from marks where concat(fnum ,std_id, std_name , rn_num ,"
                + "semester , Mod1 ,mark1, Mod2 ,mark2, Mod3 ,mark3, Mod4, mark4,avg)like ? order by fnum desc";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + searchValue + "%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[18];
                row[0] = rs.getInt(1);       // fnum
                row[1] = rs.getInt(2);       // std_id
                row[2] = rs.getString(3);    // std_name
                row[3] = rs.getString(4);    // rn_num
                row[4] = rs.getInt(5);       // semester
                row[5] = rs.getString(6);    // mod1
                row[6] = rs.getDouble(7);    // mark1
                row[7] = rs.getString(8);    // mod1
                row[8] = rs.getString(9);    // mod2
                row[9] = rs.getDouble(10);    // mark2
                 row[10] = rs.getString(11);    // mod1
                row[11] = rs.getString(12);   // mod3
                row[12] = rs.getDouble(13);  // mark3
                 row[13] = rs.getString(14);    // mod1
                row[14] = rs.getString(15);  // mod4
                row[15] = rs.getDouble(16);  // mark4
                 row[16] = rs.getString(17);    // mod1
                row[17] = rs.getDouble(18);  // avg
                model.addRow(row);
                
            }
        } catch (SQLException ex) {
            Logger.getLogger(Marks.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void getMarkIDValue(JTable table, String searchValue) {
        String sql = "select * from marks where std_id like ? order by fnum desc";

        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + searchValue + "%");
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[18];
                row[0] = rs.getInt(1);       // fnum
                row[1] = rs.getInt(2);       // std_id
                row[2] = rs.getString(3);    // std_name
                row[3] = rs.getString(4);    // rn_num
                row[4] = rs.getInt(5);       // semester
                row[5] = rs.getString(6);    // mod1
                row[6] = rs.getDouble(7);    // mark1
                row[7] = rs.getString(8);    // mod1
                row[8] = rs.getString(9);    // mod2
                row[9] = rs.getDouble(10);    // mark2
                 row[10] = rs.getString(11);    // mod1
                row[11] = rs.getString(12);   // mod3
                row[12] = rs.getDouble(13);  // mark3
                 row[13] = rs.getString(14);    // mod1
                row[14] = rs.getString(15);  // mod4
                row[15] = rs.getDouble(16);  // mark4
                 row[16] = rs.getString(17);    // mod1
                row[17] = rs.getDouble(18);  // avg
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Marks.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    //update marks
    public void update(int num, double mark1,String grd1, double mark2,String grd2,double mark3,String grd3,double mark4,String grd4, double avg) {

        String sql = "update marks set mark1=?,grd1=?, mark2=?,grd2=?, mark3=?,grd3=?, mark4=?,grd4=?, avg=? where fnum=? ";
        try {
            ps = con.prepareStatement(sql);           
            ps.setDouble(1, mark1);
            ps.setString(2, grd1);
            ps.setDouble(3, mark2);
              ps.setString(4, grd2);
            ps.setDouble(5, mark3);
              ps.setString(6, grd3);
            ps.setDouble(7, mark4);
              ps.setString(8, grd4);
            ps.setDouble(9, avg);
            ps.setInt(10, num);
          
            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(null, "Marks update successfully");
            }

        } catch (SQLException ex) {
            Logger.getLogger(Marks.class.getName()).log(Level.SEVERE, null, ex);
        }

    }
}

//marks , fnum, std_id, std_name, rn_num, semester, mod1, mark1, Mod2, mark2, mod3, mark3, mod4, mark4	

