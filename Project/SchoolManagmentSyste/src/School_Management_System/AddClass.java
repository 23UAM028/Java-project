package School_Management_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddClass extends JFrame implements ActionListener {

    JTextField tfClassId, tfClassName, tfTeacher;
    JButton btnSave, btnCancel;

    public AddClass() {
        setTitle("Add New Class");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Input Fields
        add(new JLabel("Class ID:"));
        tfClassId = new JTextField();
        add(tfClassId);

        add(new JLabel("Class Name:"));
        tfClassName = new JTextField();
        add(tfClassName);

        add(new JLabel("Class Teacher:"));
        tfTeacher = new JTextField();
        add(tfTeacher);

        // Buttons
        btnSave = new JButton("Save");
        btnCancel = new JButton("Cancel");
        add(btnSave);
        add(btnCancel);

        btnSave.addActionListener(this);
        btnCancel.addActionListener(e -> dispose());

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String classId = tfClassId.getText().trim();
        String className = tfClassName.getText().trim();
        String classTeacher = tfTeacher.getText().trim();

        if (classId.isEmpty() || className.isEmpty() || classTeacher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "INSERT INTO classes (class_id, class_name, class_teacher) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, classId);
            pst.setString(2, className);
            pst.setString(3, classTeacher);

            int rows = pst.executeUpdate();
            con.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Class added successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add class.");
            }

        } catch (SQLIntegrityConstraintViolationException dup) {
            JOptionPane.showMessageDialog(this, "Class ID already exists!");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new AddClass();
    }
}
