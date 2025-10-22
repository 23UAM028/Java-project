package School_Management_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddFeeStructure extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l5;
    JTextField tfClass, tfTuitionFee, tfExamFee, tfOtherFees;
    JButton btnAdd, btnCancel;

    public AddFeeStructure() {
        setTitle("Add Fee Structure");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        l1 = new JLabel("Add Fee Structure");
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setBounds(100, 20, 200, 30);
        add(l1);

        l2 = new JLabel("Class:");
        l2.setBounds(50, 70, 100, 25);
        add(l2);

        tfClass = new JTextField();
        tfClass.setBounds(150, 70, 180, 25);
        add(tfClass);

        l3 = new JLabel("Tuition Fee:");
        l3.setBounds(50, 110, 100, 25);
        add(l3);

        tfTuitionFee = new JTextField();
        tfTuitionFee.setBounds(150, 110, 180, 25);
        add(tfTuitionFee);

        l4 = new JLabel("Exam Fee:");
        l4.setBounds(50, 150, 100, 25);
        add(l4);

        tfExamFee = new JTextField();
        tfExamFee.setBounds(150, 150, 180, 25);
        add(tfExamFee);

        l5 = new JLabel("Other Fees:");
        l5.setBounds(50, 190, 100, 25);
        add(l5);

        tfOtherFees = new JTextField();
        tfOtherFees.setBounds(150, 190, 180, 25);
        add(tfOtherFees);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(80, 240, 100, 30);
        btnAdd.addActionListener(this);
        add(btnAdd);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(220, 240, 100, 30);
        btnCancel.addActionListener(e -> dispose());
        add(btnCancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String className = tfClass.getText().trim();
        String tuitionFeeStr = tfTuitionFee.getText().trim();
        String examFeeStr = tfExamFee.getText().trim();
        String otherFeesStr = tfOtherFees.getText().trim();
        String term = "Term 1"; 

        if (className.isEmpty() || tuitionFeeStr.isEmpty() || examFeeStr.isEmpty() || otherFeesStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double tuitionFee, examFee, otherFees;

        try {
            tuitionFee = Double.parseDouble(tuitionFeeStr);
            examFee = Double.parseDouble(examFeeStr);
            otherFees = Double.parseDouble(otherFeesStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for fees.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double totalFee = tuitionFee + examFee + otherFees;

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410")) {

            // Step 1: Check for duplicates
            String checkQuery = "SELECT COUNT(*) FROM fee_structure WHERE class_name = ? AND term = ?";
            try (PreparedStatement checkStmt = con.prepareStatement(checkQuery)) {
                checkStmt.setString(1, className);
                checkStmt.setString(2, term);

                ResultSet rs = checkStmt.executeQuery();
                rs.next();
                int count = rs.getInt(1);

                if (count > 0) {
                    JOptionPane.showMessageDialog(this, "Fee structure already exists for this class and term.", "Duplicate Entry", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Step 2: Insert if not duplicate
            String insertQuery = "INSERT INTO fee_structure (class_name, fee_amount, term) VALUES (?, ?, ?)";
            try (PreparedStatement pst = con.prepareStatement(insertQuery)) {
                pst.setString(1, className);
                pst.setDouble(2, totalFee);
                pst.setString(3, term);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Fee structure added successfully.");
                    dispose(); 
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add fee structure.");
                }
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new AddFeeStructure();
    }
}
