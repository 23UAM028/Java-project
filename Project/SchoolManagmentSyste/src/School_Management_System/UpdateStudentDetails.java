package School_Management_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateStudentDetails extends JFrame implements ActionListener {

    JLabel lblId, lblName, lblEmail, lblPhone, lblClass, lblAddress, lblGender, lblDob, lblSearchId;
    JTextField tfId, tfName, tfEmail, tfPhone, tfClass, tfDob, tfSearchId;
    JTextArea taAddress;
    JComboBox<String> comboGender;
    JButton btnSearch, btnUpdate, btnCancel;

    public UpdateStudentDetails() {
        setTitle("Update Student Details");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        lblSearchId = new JLabel("Enter Student ID to Search:");
        lblSearchId.setBounds(30, 20, 200, 25);
        add(lblSearchId);

        tfSearchId = new JTextField();
        tfSearchId.setBounds(240, 20, 200, 25);
        add(tfSearchId);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(180, 60, 100, 30);
        btnSearch.addActionListener(this);
        add(btnSearch);

        lblId = new JLabel("Student ID:");
        lblId.setBounds(30, 110, 100, 25);
        add(lblId);

        tfId = new JTextField();
        tfId.setBounds(150, 110, 290, 25);
        tfId.setEditable(false);
        add(tfId);

        lblName = new JLabel("Name:");
        lblName.setBounds(30, 150, 100, 25);
        add(lblName);

        tfName = new JTextField();
        tfName.setBounds(150, 150, 290, 25);
        add(tfName);

        lblEmail = new JLabel("Email:");
        lblEmail.setBounds(30, 190, 100, 25);
        add(lblEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(150, 190, 290, 25);
        add(tfEmail);

        lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(30, 230, 100, 25);
        add(lblPhone);

        tfPhone = new JTextField();
        tfPhone.setBounds(150, 230, 290, 25);
        add(tfPhone);

        lblClass = new JLabel("Class:");
        lblClass.setBounds(30, 270, 100, 25);
        add(lblClass);

        tfClass = new JTextField();
        tfClass.setBounds(150, 270, 290, 25);
        add(tfClass);

        lblGender = new JLabel("Gender:");
        lblGender.setBounds(30, 310, 100, 25);
        add(lblGender);

        comboGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        comboGender.setBounds(150, 310, 290, 25);
        add(comboGender);

        lblDob = new JLabel("Date of Birth (YYYY-MM-DD):");
        lblDob.setBounds(30, 350, 200, 25);
        add(lblDob);

        tfDob = new JTextField();
        tfDob.setBounds(230, 350, 210, 25);
        add(tfDob);

        lblAddress = new JLabel("Address:");
        lblAddress.setBounds(30, 390, 100, 25);
        add(lblAddress);

        taAddress = new JTextArea();
        taAddress.setBounds(150, 390, 290, 60);
        taAddress.setLineWrap(true);
        taAddress.setWrapStyleWord(true);
        add(taAddress);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(100, 470, 120, 30);
        btnUpdate.addActionListener(this);
        btnUpdate.setEnabled(false);
        add(btnUpdate);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(260, 470, 120, 30);
        btnCancel.addActionListener(e -> dispose());
        add(btnCancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            String searchId = tfSearchId.getText().trim();

            if (searchId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Student ID to search.");
                return;
            }

            try {
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

                String sql = "SELECT * FROM students WHERE student_id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, searchId);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    tfId.setText(rs.getString("student_id"));
                    tfName.setText(rs.getString("name"));
                    tfEmail.setText(rs.getString("email"));
                    tfPhone.setText(rs.getString("phone"));
                    tfClass.setText(rs.getString("class"));
                    comboGender.setSelectedItem(rs.getString("gender"));
                    tfDob.setText(rs.getString("dob"));
                    taAddress.setText(rs.getString("address"));

                    btnUpdate.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Student ID not found.");
                    btnUpdate.setEnabled(false);
                    clearFields();
                }

                con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }

        } else if (e.getSource() == btnUpdate) {
            // Validate fields before update
            if (tfName.getText().trim().isEmpty() || tfEmail.getText().trim().isEmpty() ||
                tfPhone.getText().trim().isEmpty() || tfClass.getText().trim().isEmpty() ||
                tfDob.getText().trim().isEmpty() || taAddress.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Please fill all fields before updating.");
                return;
            }

            try {
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

                String sql = "UPDATE students SET name=?, email=?, phone=?, class=?, gender=?, dob=?, address=? WHERE student_id=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, tfName.getText().trim());
                pst.setString(2, tfEmail.getText().trim());
                pst.setString(3, tfPhone.getText().trim());
                pst.setString(4, tfClass.getText().trim());
                pst.setString(5, (String) comboGender.getSelectedItem());
                pst.setString(6, tfDob.getText().trim());
                pst.setString(7, taAddress.getText().trim());
                pst.setString(8, tfId.getText().trim());

                int rowsUpdated = pst.executeUpdate();

                if (rowsUpdated > 0) {
                    JOptionPane.showMessageDialog(this, "Student details updated successfully!");
                    clearFields();
                    btnUpdate.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update student details.");
                }

                con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        }
    }

    private void clearFields() {
        tfId.setText("");
        tfName.setText("");
        tfEmail.setText("");
        tfPhone.setText("");
        tfClass.setText("");
        tfDob.setText("");
        comboGender.setSelectedIndex(0);
        taAddress.setText("");
        tfSearchId.setText("");
    }

    public static void main(String[] args) {
        new UpdateStudentDetails();
    }
}
