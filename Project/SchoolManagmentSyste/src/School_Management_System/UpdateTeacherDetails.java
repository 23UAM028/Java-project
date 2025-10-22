package School_Management_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateTeacherDetails extends JFrame implements ActionListener {

    JComboBox<String> comboTeacherId;
    JTextField tfName, tfEmail, tfPhone, tfSubject;
    JPasswordField pfPassword;
    JButton btnUpdate, btnCancel;

    public UpdateTeacherDetails() {
        setTitle("Update Teacher Details");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 10, 10));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Dropdown
        add(new JLabel("Select Teacher ID:"));
        comboTeacherId = new JComboBox<>();
        loadTeacherIds();
        add(comboTeacherId);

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

        btnUpdate = new JButton("Update");
        btnCancel = new JButton("Cancel");
        add(btnUpdate);
        add(btnCancel);

        btnUpdate.addActionListener(this);
        btnCancel.addActionListener(e -> dispose());

        comboTeacherId.addActionListener(e -> loadTeacherDetails());

        if (comboTeacherId.getItemCount() > 0) {
            loadTeacherDetails();
        }

        setVisible(true);
    }

    private void loadTeacherIds() {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");
             PreparedStatement pst = con.prepareStatement("SELECT teacher_id FROM teachers");
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                comboTeacherId.addItem(rs.getString("teacher_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading teacher IDs.");
        }
    }

    private void loadTeacherDetails() {
        String teacherId = (String) comboTeacherId.getSelectedItem();
        if (teacherId == null) return;

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");
             PreparedStatement pst = con.prepareStatement("SELECT * FROM teachers WHERE teacher_id = ?")) {

            pst.setString(1, teacherId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    tfName.setText(rs.getString("name"));
                    tfEmail.setText(rs.getString("email"));
                    tfPhone.setText(rs.getString("phone"));
                    tfSubject.setText(rs.getString("subject"));
                    pfPassword.setText(rs.getString("password"));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading teacher details.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String teacherId = (String) comboTeacherId.getSelectedItem();
        String name = tfName.getText().trim();
        String email = tfEmail.getText().trim();
        String phone = tfPhone.getText().trim();
        String subject = tfSubject.getText().trim();
        String password = new String(pfPassword.getPassword()).trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || subject.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");
             PreparedStatement pst = con.prepareStatement(
                     "UPDATE teachers SET name=?, email=?, phone=?, subject=?, password=? WHERE teacher_id=?")) {

            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, phone);
            pst.setString(4, subject);
            pst.setString(5, password);
            pst.setString(6, teacherId);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Teacher updated successfully.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Update failed.");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new UpdateTeacherDetails();
    }
}
