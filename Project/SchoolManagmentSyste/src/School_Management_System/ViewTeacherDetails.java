package School_Management_System;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewTeacherDetails extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewTeacherDetails(String username, String role) {
        if (!role.equalsIgnoreCase("Admin") && !role.equalsIgnoreCase("Faculty")) {
            JOptionPane.showMessageDialog(this, "Access Denied: Only Admin or Faculty can view teacher details.");
            dispose();
            return;
        }

        setTitle("View Teacher Details");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Teacher ID");
        model.addColumn("Name");
        model.addColumn("Email");
        model.addColumn("Phone");
        model.addColumn("Subject");

        loadData();

        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadData() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "SELECT teacher_id, name, email, phone, subject FROM teachers";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("teacher_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("subject")
                });
            }

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading teacher data.");
        }
    }

    public static void main(String[] args) {
        // Example: Admin access
        new ViewTeacherDetails("admin01", "Admin");

        
    }
}
