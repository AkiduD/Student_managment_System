package horizoncampussms;

import Code.DBconnection;
import INF.Main;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class StudentProfile {

    Connection con = DBconnection.connect();
    PreparedStatement ps;

//     public boolean isIDExits(int std_ID) {
//        try {
//            ps = con.prepareStatement("Select * from student where std_ID = ?");
//            ps.setInt(1, std_ID);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return true;
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return false;
//    }
    public boolean getDetails(int id, String rn_num) {
        try {
            String sql = "SELECT * FROM student WHERE LOWER(CONCAT(std_ID, rn_num, faculty)) LIKE ? ORDER BY std_ID DESC";
            ps = con.prepareStatement(sql);

            String searchValue = (id + rn_num).toLowerCase(); // combine both
            ps.setString(1, "%" + searchValue + "%");

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Main.Sp_std_id_box.setText(String.valueOf(rs.getInt(1)));
                Main.Sp_std_name_box.setText(rs.getString(2));
                Main.Sp_rn_box.setText(String.valueOf(rs.getInt(3)));
                Main.Sp_faculty_box.setText(rs.getString(4));
                Main.Sp_studyLevel.setText(rs.getString(5));
                Main.Sp_cnum.setText(rs.getString(8));

                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Student Id or register number not exist");
            }
        } catch (SQLException ex) {
            Logger.getLogger(StudentProfile.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public void getStdMarkValue(JTable table, String rnNum) {
        String sql = "select * from marks where rn_num=?";

        try {
            ps = con.prepareStatement(sql);
            //ps.setString(1, "%" + searchValue + "%");
            ps.setString(1, rnNum);
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            Object[] row;
            while (rs.next()) {
                row = new Object[10];
                row[0] = rs.getInt(5);       // semester
                row[1] = rs.getString(6);    // mod1
                row[2] = rs.getString(8);    // mark1
                row[3] = rs.getString(9);    // mod2
                row[4] = rs.getString(11);    // mark2
                row[5] = rs.getString(12);   // mod3
                row[6] = rs.getString(14);  // mark3
                row[7] = rs.getString(15);  // mod4
                row[8] = rs.getString(17);  // mark4
                row[9] = rs.getDouble(18);  // avg
                model.addRow(row);
            }
        } catch (SQLException ex) {
            Logger.getLogger(StudentProfile.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
