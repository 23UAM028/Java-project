package School_Management_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateClassDetails extends JFrame implements ActionListener {

    JComboBox<String> comboClassId;
    JTextField tfClassName, tfClassTeacher;
    JButton btnUpdate, btnCancel;

    public UpdateClassDetails() {
        setTitle("Update Class Details");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Class ID Dropdown
        add(new JLabel("Select Class ID:"));
        comboClassId = new JComboBox<>();
        loadClassIds();
        add(comboClassId);

        add(new JLabel("Class Name:"));
        tfClassName = new JTextField();
        add(tfClassName);

        add(new JLabel("Class Teacher:"));
        tfClassTeacher = new JTextField();
        add(tfClassTeacher);

        btnUpdate = new JButton("Update");
        btnCancel = new JButton("Cancel");
        add(btnUpdate);
        add(btnCancel);

        btnUpdate.addActionListener(this);
        btnCancel.addActionListener(e -> dispose());
        comboClassId.addActionListener(e -> loadClassDetails());

        // Load initial details
        if (comboClassId.getItemCount() > 0) {
            loadClassDetails();
        }

        setVisible(true);
    }

    private void loadClassIds() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "SELECT class_id FROM class";  // ✅ Corrected query
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                comboClassId.addItem(rs.getString("class_id"));
            }

            rs.close();
            pst.close();
            con.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading class IDs.");
        }
    }

    private void loadClassDetails() {
        String selectedId = (String) comboClassId.getSelectedItem();
        if (selectedId == null) return;

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "SELECT class_name, class_teacher FROM class WHERE class_id = ?";  // ✅ Corrected table name
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, selectedId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                tfClassName.setText(rs.getString("class_name"));
                tfClassTeacher.setText(rs.getString("class_teacher"));
            }

            rs.close();
            pst.close();
            con.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading class details.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String classId = (String) comboClassId.getSelectedItem();
        String className = tfClassName.getText().trim();
        String classTeacher = tfClassTeacher.getText().trim();

        if (classId == null || className.isEmpty() || classTeacher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "UPDATE class SET class_name = ?, class_teacher = ? WHERE class_id = ?";  // ✅ Corrected table name
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, className);
            pst.setString(2, classTeacher);
            pst.setString(3, classId);

            int rows = pst.executeUpdate();
            con.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Class details updated.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Update failed.");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error.");
        }
    }

    public static void main(String[] args) {
        new UpdateClassDetails();
    }
}
