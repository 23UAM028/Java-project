package School_Managment_System;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewMarks extends JFrame {

    JTable table;
    DefaultTableModel model;
    JScrollPane scrollPane;
    JButton deleteButton;

    Connection conn;
    Statement stmt;
    ResultSet rs;

    public ViewMarks() {
        setTitle("View Student Marks");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("Student Marks Details", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        // Table Setup
        String[] columnNames = {"ID", "Roll No", "Name", "Subject", "Marks", "Exam Type", "Date"};
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Delete Button
        deleteButton = new JButton("Delete Selected Mark");
        deleteButton.setFont(new Font("Arial", Font.BOLD, 14));
        add(deleteButton, BorderLayout.SOUTH);

        // Load data from DB
        loadMarksData();

        // Delete button action
        deleteButton.addActionListener(e -> deleteSelectedMark());

        setVisible(true);
    }

    // Load marks from the database
    public void loadMarksData() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT m.id, m.rollno, s.name, m.subject, m.marks, m.exam_type, m.date FROM marks m JOIN students s ON m.rollno = s.student_id");

            while (rs.next()) {
                int id = rs.getInt("id");
                String rollno = rs.getString("rollno");
                String name = rs.getString("name");
                String subject = rs.getString("subject");
                String marks = rs.getString("marks");
                String examType = rs.getString("exam_type");
                String date = rs.getString("date");

                model.addRow(new Object[]{id, rollno, name, subject, marks, examType, date});
            }

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Delete selected mark
    public void deleteSelectedMark() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this mark entry?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) model.getValueAt(selectedRow, 0); // ID is in column 0

            try {
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");
                PreparedStatement ps = conn.prepareStatement("DELETE FROM marks WHERE id = ?");
                ps.setInt(1, id);
                int deleted = ps.executeUpdate();

                if (deleted > 0) {
                    model.removeRow(selectedRow); // Remove from table model
                    JOptionPane.showMessageDialog(this, "Mark entry deleted successfully.");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete mark entry.", "Error", JOptionPane.ERROR_MESSAGE);
                }

                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewMarks());
    }
}
