package School_Managment_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;

public class SubmitStudentFee extends JFrame implements ActionListener {

    JLabel lblStudentId, lblFeeType, lblAmount, lblPaymentDate;
    JTextField tfStudentId, tfFeeType, tfAmount, tfPaymentDate;
    JButton btnSubmit, btnCancel;

    public SubmitStudentFee() {
        setTitle("Submit Student Fee");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        lblStudentId = new JLabel("Student ID:");
        lblStudentId.setBounds(30, 30, 100, 25);
        add(lblStudentId);

        tfStudentId = new JTextField();
        tfStudentId.setBounds(150, 30, 200, 25);
        add(tfStudentId);

        lblFeeType = new JLabel("Fee Type:");
        lblFeeType.setBounds(30, 70, 100, 25);
        add(lblFeeType);

        tfFeeType = new JTextField();
        tfFeeType.setBounds(150, 70, 200, 25);
        add(tfFeeType);

        lblAmount = new JLabel("Amount:");
        lblAmount.setBounds(30, 110, 100, 25);
        add(lblAmount);

        tfAmount = new JTextField();
        tfAmount.setBounds(150, 110, 200, 25);
        add(tfAmount);

        lblPaymentDate = new JLabel("Payment Date (YYYY-MM-DD):");
        lblPaymentDate.setBounds(30, 150, 200, 25);
        add(lblPaymentDate);

        tfPaymentDate = new JTextField(LocalDate.now().toString());
        tfPaymentDate.setBounds(230, 150, 120, 25);
        add(tfPaymentDate);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(80, 200, 100, 30);
        btnSubmit.addActionListener(this);
        add(btnSubmit);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(210, 200, 100, 30);
        btnCancel.addActionListener(e -> dispose());
        add(btnCancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String studentId = tfStudentId.getText().trim();
        String feeType = tfFeeType.getText().trim();
        String amountStr = tfAmount.getText().trim();
        String paymentDate = tfPaymentDate.getText().trim();

        if (studentId.isEmpty() || feeType.isEmpty() || amountStr.isEmpty() || paymentDate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Amount must be positive.");
                return;
            }
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Invalid amount format.");
            return;
        }

        // Validate date format (basic)
        if (!paymentDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this, "Date must be in YYYY-MM-DD format.");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            // Optional: Check if student exists
            PreparedStatement pstCheck = con.prepareStatement("SELECT * FROM students WHERE student_id=?");
            pstCheck.setString(1, studentId);
            ResultSet rs = pstCheck.executeQuery();
            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "Student ID does not exist.");
                con.close();
                return;
            }

            String sql = "INSERT INTO student_fees (student_id, fee_type, amount, payment_date) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, studentId);
            pst.setString(2, feeType);
            pst.setDouble(3, amount);
            pst.setDate(4, Date.valueOf(paymentDate));

            int rowsInserted = pst.executeUpdate();

            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Fee submitted successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to submit fee.");
            }

            con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        tfStudentId.setText("");
        tfFeeType.setText("");
        tfAmount.setText("");
        tfPaymentDate.setText(LocalDate.now().toString());
    }

    public static void main(String[] args) {
        new SubmitStudentFee();
    }
}
