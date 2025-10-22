package School_Managment_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class EnterMarks extends JFrame implements ActionListener {

    private JComboBox<String> comboStudents;
    private JTextField tfMaths, tfScience, tfEnglish;
    private JButton btnSave, btnCancel;
    private String teacherUsername;

    public EnterMarks(String teacherUsername) {
        this.teacherUsername = teacherUsername;

        setTitle("Enter Marks - Teacher: " + teacherUsername);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Student selection
        add(new JLabel("Select Student:"));
        comboStudents = new JComboBox<>();
        add(comboStudents);

        // Load students into combo box
        loadStudents();

        // Subjects and marks input
        add(new JLabel("Maths:"));
        tfMaths = new JTextField();
        add(tfMaths);

        add(new JLabel("Science:"));
        tfScience = new JTextField();
        add(tfScience);

        add(new JLabel("English:"));
        tfEnglish = new JTextField();
        add(tfEnglish);

        // Buttons
        btnSave = new JButton("Save Marks");
        btnCancel = new JButton("Cancel");
        add(btnSave);
        add(btnCancel);

        btnSave.addActionListener(this);
        btnCancel.addActionListener(e -> this.dispose());

        setVisible(true);
    }

    private void loadStudents() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "SELECT student_id, name FROM students ORDER BY name";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String id = rs.getString("student_id");
                String name = rs.getString("name");
                comboStudents.addItem(id + " - " + name);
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
            saveMarks();
        }
    }

    private void saveMarks() {
        String selectedStudent = (String) comboStudents.getSelectedItem();
        if (selectedStudent == null) {
            JOptionPane.showMessageDialog(this, "Please select a student.");
            return;
        }

        // Extract student_id from combo box item "id - name"
        String studentId = selectedStudent.split(" - ")[0];

        int maths, science, english;
        try {
            maths = Integer.parseInt(tfMaths.getText().trim());
            science = Integer.parseInt(tfScience.getText().trim());
            english = Integer.parseInt(tfEnglish.getText().trim());

            // Simple validation for marks range 0-100
            if (maths < 0 || maths > 100 || science < 0 || science > 100 || english < 0 || english > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric marks.");
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String sql = "INSERT INTO marks (rollno, subject, marks, exam_type, date) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            // Assuming exam_type and date are fixed or you can add UI inputs for them
            String examType = "Midterm";  // or get it dynamically
            java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());

            // Insert Maths marks
            pst.setString(1, studentId);
            pst.setString(2, "Maths");
            pst.setInt(3, maths);
            pst.setString(4, examType);
            pst.setDate(5, currentDate);
            pst.executeUpdate();

            // Insert Science marks
            pst.setString(1, studentId);
            pst.setString(2, "Science");
            pst.setInt(3, science);
            pst.setString(4, examType);
            pst.setDate(5, currentDate);
            pst.executeUpdate();

            // Insert English marks
            pst.setString(1, studentId);
            pst.setString(2, "English");
            pst.setInt(3, english);
            pst.setString(4, examType);
            pst.setDate(5, currentDate);
            pst.executeUpdate();

            con.close();

            JOptionPane.showMessageDialog(this, "Marks saved successfully!");
            this.dispose();

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving marks: " + ex.getMessage());
        }
    }

    // For testing
    public static void main(String[] args) {
        new EnterMarks("teacher01");
    }
}
