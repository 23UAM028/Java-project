package School_Managment_System;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ShowStudentResult extends JFrame implements ActionListener {

    JLabel lblTitle, lblRoll;
    JTextField tfRoll;
    JButton btnSearch;
    JTable table;
    DefaultTableModel model;
    JScrollPane scrollPane;

    JLabel lblTotal, lblAverage;

    public ShowStudentResult() {
        setTitle("Show Student Result");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        lblTitle = new JLabel("Check Student Result");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setBounds(280, 20, 300, 30);
        add(lblTitle);

        lblRoll = new JLabel("Enter Roll Number:");
        lblRoll.setBounds(50, 80, 150, 30);
        add(lblRoll);

        tfRoll = new JTextField();
        tfRoll.setBounds(200, 80, 200, 30);
        add(tfRoll);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(420, 80, 100, 30);
        btnSearch.addActionListener(this);
        add(btnSearch);

        // Table
        String[] columns = {"Subject", "Marks", "Exam Type", "Date"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 130, 680, 200);
        add(scrollPane);

        lblTotal = new JLabel("Total: ");
        lblTotal.setFont(new Font("Arial", Font.PLAIN, 16));
        lblTotal.setBounds(50, 350, 200, 30);
        add(lblTotal);

        lblAverage = new JLabel("Average: ");
        lblAverage.setFont(new Font("Arial", Font.PLAIN, 16));
        lblAverage.setBounds(250, 350, 200, 30);
        add(lblAverage);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String roll = tfRoll.getText().trim();

        if (roll.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a roll number.");
            return;
        }

        model.setRowCount(0); // Clear old data

        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String query = "SELECT subject, marks, exam_type, date FROM marks WHERE rollno = ?";
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, roll);
            ResultSet rs = pst.executeQuery();

            double total = 0;
            int count = 0;

            while (rs.next()) {
                String subject = rs.getString("subject");
                double marks = rs.getDouble("marks");
                String examType = rs.getString("exam_type");
                String date = rs.getString("date");

                total += marks;
                count++;

                model.addRow(new Object[]{subject, marks, examType, date});
            }

            if (count == 0) {
                JOptionPane.showMessageDialog(this, "No results found for this roll number.");
                lblTotal.setText("Total: ");
                lblAverage.setText("Average: ");
            } else {
                lblTotal.setText("Total: " + total);
                lblAverage.setText("Average: " + String.format("%.2f", (total / count)));
            }

            conn.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error fetching result: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new ShowStudentResult();
    }
}
