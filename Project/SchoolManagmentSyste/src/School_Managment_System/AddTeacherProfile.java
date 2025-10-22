package School_Managment_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddTeacherProfile extends JFrame implements ActionListener {

    JTextField tfId, tfName, tfEmail, tfPhone, tfSubject;
    JPasswordField pfPassword;
    JButton btnSave, btnCancel;

    public AddTeacherProfile() {
        setTitle("Add Teacher Profile");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Labels & Inputs
        add(new JLabel("Teacher ID:"));
        tfId = new JTextField();
        add(tfId);

        add(new JLabel("Name:"));
        tfName = new JTextField();
        add(tfName);

        add(new JLabel("Email:"));
        tfEmail = new JTextField();
        add(tfEmail);

        add(new JLabel("Phone:"));
        tfPhone = new JTextField();
        add(tfPhone);

        add(new JLabel("Subject:"));
        tfSubject = new JTextField();
        add(tfSubject);

        add(new JLabel("Password:"));
        pfPassword = new JPasswordField();
        add(pfPassword);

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
        String email = tfEmail.getText().trim();
        String phone = tfPhone.getText().trim();
        String subject = tfSubject.getText().trim();
        String password = new String(pfPassword.getPassword()).trim();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty() || subject.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "INSERT INTO teachers (teacher_id, name, email, phone, subject, password) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, id);
            pst.setString(2, name);
            pst.setString(3, email);
            pst.setString(4, phone);
            pst.setString(5, subject);
            pst.setString(6, password); // You may hash this before storing

            int rows = pst.executeUpdate();

            con.close();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Teacher profile added successfully!");
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add teacher.");
            }

        } catch (SQLIntegrityConstraintViolationException dup) {
            JOptionPane.showMessageDialog(this, "Teacher ID already exists!");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new AddTeacherProfile();
    }
}
