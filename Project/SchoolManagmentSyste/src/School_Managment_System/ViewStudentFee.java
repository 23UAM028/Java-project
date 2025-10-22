package School_Managment_System;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewStudentFee extends JFrame implements ActionListener {

    JLabel lblSearch;
    JTextField tfSearch;
    JButton btnSearch, btnRefresh;
    JTable table;
    DefaultTableModel model;
    JScrollPane scrollPane;

    public ViewStudentFee() {
        setTitle("View Student Fees");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel with search
        JPanel topPanel = new JPanel();
        lblSearch = new JLabel("Search by Student ID:");
        tfSearch = new JTextField(15);
        btnSearch = new JButton("Search");
        btnRefresh = new JButton("Refresh");

        topPanel.add(lblSearch);
        topPanel.add(tfSearch);
        topPanel.add(btnSearch);
        topPanel.add(btnRefresh);

        add(topPanel, BorderLayout.NORTH);

        // Table setup
        String[] columns = {"Fee ID", "Student ID", "Fee Type", "Amount", "Payment Date"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        btnSearch.addActionListener(this);
        btnRefresh.addActionListener(this);

        loadData(null);

        setVisible(true);
    }

    private void loadData(String studentId) {
        model.setRowCount(0); // Clear existing data

        String query;
        if (studentId == null || studentId.isEmpty()) {
            query = "SELECT * FROM student_fees ORDER BY payment_date DESC";
        } else {
            query = "SELECT * FROM student_fees WHERE student_id LIKE ? ORDER BY payment_date DESC";
        }

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");
             PreparedStatement pst = con.prepareStatement(query)) {

            if (studentId != null && !studentId.isEmpty()) {
                pst.setString(1, "%" + studentId + "%");
            }

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                int feeId = rs.getInt("fee_id");
                String sid = rs.getString("student_id");
                String feeType = rs.getString("fee_type");
                double amount = rs.getDouble("amount");
                Date paymentDate = rs.getDate("payment_date");

                model.addRow(new Object[]{feeId, sid, feeType, amount, paymentDate});
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSearch) {
            String searchTerm = tfSearch.getText().trim();
            loadData(searchTerm);
        } else if (e.getSource() == btnRefresh) {
            tfSearch.setText("");
            loadData(null);
        }
    }

    public static void main(String[] args) {
        new ViewStudentFee();
    }
}
