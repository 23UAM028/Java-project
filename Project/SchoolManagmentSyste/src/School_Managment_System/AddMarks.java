package School_Managment_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddMarks extends JFrame implements ActionListener {
    
    JLabel l1, l2, l3, l4, l5;
    JTextField t1, t2, t3;
    JComboBox<String> subjectBox, examTypeBox;
    JButton b1, b2;
    
    Connection conn;
    PreparedStatement pst;
    ResultSet rs;
    
    public AddMarks() {
        super("Add Student Marks");
        
        setSize(500, 400);
        setLocation(400, 150);
        setLayout(null);
        
        l1 = new JLabel("Add Student Marks");
        l1.setFont(new Font("Serif", Font.BOLD, 22));
        l1.setBounds(150, 20, 300, 30);
        add(l1);
        
        l2 = new JLabel("Roll No:");
        l2.setBounds(50, 80, 120, 30);
        add(l2);
        
        t1 = new JTextField();
        t1.setBounds(180, 80, 200, 30);
        add(t1);
        
        l3 = new JLabel("Student Name:");
        l3.setBounds(50, 120, 120, 30);
        add(l3);
        
        t2 = new JTextField();
        t2.setBounds(180, 120, 200, 30);
        add(t2);
        
        l4 = new JLabel("Subject:");
        l4.setBounds(50, 160, 120, 30);
        add(l4);
        
        subjectBox = new JComboBox<>();
        subjectBox.setBounds(180, 160, 200, 30);
        add(subjectBox);
        
        // Load subjects from DB
        loadSubjects();
        
        l5 = new JLabel("Marks:");
        l5.setBounds(50, 200, 120, 30);
        add(l5);
        
        t3 = new JTextField();
        t3.setBounds(180, 200, 200, 30);
        add(t3);
        
        JLabel l6 = new JLabel("Exam Type:");
        l6.setBounds(50, 240, 120, 30);
        add(l6);
        
        String[] exams = {"Midterm", "Final", "Assignment", "Other"};
        examTypeBox = new JComboBox<>(exams);
        examTypeBox.setBounds(180, 240, 200, 30);
        add(examTypeBox);
        
        b1 = new JButton("Add");
        b1.setBounds(100, 300, 100, 40);
        b1.addActionListener(this);
        add(b1);
        
        b2 = new JButton("Cancel");
        b2.setBounds(230, 300, 100, 40);
        b2.addActionListener(this);
        add(b2);
        
        setVisible(true);
    }
    
    // Load subjects into dropdown from DB
    public void loadSubjects() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");
            Statement stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT subject_name FROM subjects");
            
            while (rs.next()) {
                subjectBox.addItem(rs.getString("subject_name"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading subjects: " + e.getMessage());
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            String rollno = t1.getText();
            String name = t2.getText();
            String subject = (String) subjectBox.getSelectedItem();
            String marks = t3.getText();
            String examType = (String) examTypeBox.getSelectedItem();
            
            try {
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");
                String sql = "INSERT INTO marks (rollno, name, subject, marks, exam_type, date) VALUES (?, ?, ?, ?, ?, NOW())";
                pst = conn.prepareStatement(sql);
                pst.setString(1, rollno);
                pst.setString(2, name);
                pst.setString(3, subject);
                pst.setString(4, marks);
                pst.setString(5, examType);
                
                int i = pst.executeUpdate();
                if (i > 0) {
                    JOptionPane.showMessageDialog(null, "Marks Added Successfully!");
                    t1.setText("");
                    t2.setText("");
                    t3.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Error adding marks!");
                }
                
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
            }
            
        } else if (ae.getSource() == b2) {
            setVisible(false);
        }
    }
    
    public static void main(String[] args) {
        new AddMarks();
    }
}

