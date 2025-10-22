package School_Managment_System;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MarkAttendance extends JFrame implements ActionListener {

    private JTable table;
    private JButton btnSave, btnCancel;
    private String teacherUsername;

    private DefaultTableModel model;

    public MarkAttendance(String teacherUsername) {
        this.teacherUsername = teacherUsername;

        setTitle("Mark Attendance - Teacher: " + teacherUsername);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table columns: Student ID, Name, Present (checkbox)
        String[] columns = {" student_id", "Student Name", "Present"};

        model = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 2) return Boolean.class; // Checkbox column
                return String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2; // Only Present column editable
            }
        };

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons panel
        JPanel panelButtons = new JPanel();
        btnSave = new JButton("Save Attendance");
        btnCancel = new JButton("Cancel");
        panelButtons.add(btnSave);
        panelButtons.add(btnCancel);

        add(panelButtons, BorderLayout.SOUTH);

        // Load students into table
        loadStudents();

        // Add action listeners
        btnSave.addActionListener(this);
        btnCancel.addActionListener(e -> this.dispose());

        setVisible(true);
    }

    private void loadStudents() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql ="SELECT student_id, name FROM students ORDER BY name";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String id = rs.getString("student_id");
                String name = rs.getString("name");
                model.addRow(new Object[]{id, name, false});
            }

            con.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading students: " + ex.getMessage());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSave) {
            saveAttendance();
        }
    }

    private void saveAttendance() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            // Use current date for attendance
            java.sql.Date today = new java.sql.Date(System.currentTimeMillis());

            String insertSQL = "INSERT INTO attendance (student_id, attendance_date, present, marked_by) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(insertSQL);

            for (int i = 0; i < model.getRowCount(); i++) {
                String studentId = (String) model.getValueAt(i, 0);
                Boolean present = (Boolean) model.getValueAt(i, 2);

                pst.setString(1, studentId);
                pst.setDate(2, today);
                pst.setBoolean(3, present != null && present);
                pst.setString(4, teacherUsername);
                pst.addBatch();
            }

            pst.executeBatch();

            con.close();

            JOptionPane.showMessageDialog(this, "Attendance saved successfully!");
            this.dispose();

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving attendance: " + ex.getMessage());
        }
    }

    // For testing purpose
    public static void main(String[] args) {
        new MarkAttendance("teacher01");
    }
}
