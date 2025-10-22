package School_Management_System;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ViewAttendance extends JFrame {

    JTable table;
    String studentId;
    JLabel studentInfoLabel;

    public ViewAttendance(String studentId) {
        this.studentId = studentId;

        setTitle("View Attendance");
        setSize(600, 400);
        setLocationRelativeTo(null); // Center on screen
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top label showing student name
        studentInfoLabel = new JLabel("Fetching student info...");
        studentInfoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        studentInfoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(studentInfoLabel, BorderLayout.NORTH);

        // Table UI
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Load student name and attendance
        loadStudentInfoAndAttendance();

        setVisible(true);
    }

    private void loadStudentInfoAndAttendance() {
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            // 1. Get student name from 'students' table (if it exists)
            String nameQuery = "SELECT name FROM students WHERE student_id = ?";
            pst = con.prepareStatement(nameQuery);
            pst.setString(1, studentId);
            rs = pst.executeQuery();

            String studentName = studentId; // Default fallback

            if (rs.next()) {
                studentName = rs.getString("name");
            }
            rs.close();
            pst.close();

            // Set label at top
            studentInfoLabel.setText("Attendance for: " + studentName + " (ID: " + studentId + ")");

            // 2. Fetch attendance data
            String attendanceQuery = "SELECT attendance_date, present, marked_by FROM attendance WHERE student_id = ?";
            pst = con.prepareStatement(attendanceQuery);
            pst.setString(1, studentId);
            rs = pst.executeQuery();

            if (!rs.isBeforeFirst()) {
                JOptionPane.showMessageDialog(this, "No attendance records found for student ID: " + studentId);
            } else {
                table.setModel(DbUtils.resultSetToTableModel(rs));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    // Test independently
    public static void main(String[] args) {
        // Use a valid student_id that exists in both 'students' and 'attendance' tables
        new ViewAttendance("Digvijay"); // or "Haris", "Dikshant"
    }
}
