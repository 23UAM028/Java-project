package School_Management_System;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewStudent extends JFrame {

    JTable table;
    DefaultTableModel model;
    JScrollPane scrollPane;

    Connection conn;
    Statement stmt;
    ResultSet rs;

    public ViewStudent() {
        setTitle("View Student Details");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("All Student Details", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        add(heading, BorderLayout.NORTH);

        // Table Setup
        String[] columnNames = {
            "Student ID", "Name", "Gender", "DOB", "Class", "Phone", "Email", "Address"
        };
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadStudentData();  // Load from DB

        setVisible(true);
    }

    // Load student records from database
    public void loadStudentData() {
        try {
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410"
            );
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                String id = rs.getString("student_id");
                String name = rs.getString("name");
                String gender = rs.getString("gender");
                String dob = rs.getString("dob");
                String className = rs.getString("class");
                String phone = rs.getString("phone");
                String email = rs.getString("email");
                String address = rs.getString("address");

                model.addRow(new Object[]{
                    id, name, gender, dob, className, phone, email, address
                });
            }

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading student data:\n" + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewStudent());
    }
}
