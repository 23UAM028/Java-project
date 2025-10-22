package School_Management_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddStudentDetails extends JFrame implements ActionListener {

    JTextField tfId, tfName, tfClass, tfEmail, tfPhone;
    JPasswordField pfPassword;
    JButton btnSave, btnCancel;

    public AddStudentDetails() {
        setTitle("Add Student Details");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Labels & Input Fields
        add(new JLabel("Student ID:"));
        tfId = new JTextField();
        add(tfId);

        add(new JLabel("Name:"));
        tfName = new JTextField();
        add(tfName);

        add(new JLabel("Class:"));
        tfClass = new JTextField();
        add(tfClass);

        add(new JLabel("Email:"));
        tfEmail = new JTextField();
        add(tfEmail);

        add(new JLabel("Phone:"));
        tfPhone = new JTextField();
        add(tfPhone);

        add(new JLabel("Password:"));
        pfPassword = new JPasswordField();
        add(pfPassword);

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
        String id = tfId.getText().trim();
        String name = tfName.getText().trim();
        String className = tfClass.getText().trim();
        String email = tfEmail.getText().trim();
        String phone = tfPhone.getText().trim();
        String password = new String(pfPassword.getPassword()).trim();

        if (id.isEmpty() || name.isEmpty() || className.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "INSERT INTO students (student_id, name, class, email, phone, password) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, id);
            pst.setString(2, name);
            pst.setString(3, className);
            pst.setString(4, email);
            pst.setString(5, phone);
            pst.setString(6, password);

            int rows = pst.executeUpdate();
            con.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Student added successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add student.");
            }

        } catch (SQLIntegrityConstraintViolationException dup) {
            JOptionPane.showMessageDialog(this, "Student ID already exists!");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    // For standalone testing
    public static void main(String[] args) {
        new AddStudentDetails();
    }
}
