package School_Managment_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddSubjectDetails extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4;
    JTextField tfSubjectID, tfSubjectName, tfSubjectCode;
    JTextArea taDescription;
    JButton btnAdd, btnCancel;

    public AddSubjectDetails() {
        setTitle("Add Subject Details");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        l1 = new JLabel("Add Subject Details");
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setBounds(100, 20, 250, 30);
        add(l1);

        l2 = new JLabel("Subject ID:");
        l2.setBounds(50, 70, 100, 25);
        add(l2);

        tfSubjectID = new JTextField();
        tfSubjectID.setBounds(150, 70, 180, 25);
        add(tfSubjectID);

        l3 = new JLabel("Subject Name:");
        l3.setBounds(50, 110, 100, 25);
        add(l3);

        tfSubjectName = new JTextField();
        tfSubjectName.setBounds(150, 110, 180, 25);
        add(tfSubjectName);

        l4 = new JLabel("Subject Code:");
        l4.setBounds(50, 150, 100, 25);
        add(l4);

        tfSubjectCode = new JTextField();
        tfSubjectCode.setBounds(150, 150, 180, 25);
        add(tfSubjectCode);

        JLabel l5 = new JLabel("Description:");
        l5.setBounds(50, 190, 100, 25);
        add(l5);

        taDescription = new JTextArea();
        taDescription.setLineWrap(true);
        taDescription.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(taDescription);
        scrollPane.setBounds(150, 190, 180, 80);
        add(scrollPane);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(80, 300, 100, 30);
        btnAdd.addActionListener(this);
        add(btnAdd);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(220, 300, 100, 30);
        btnCancel.addActionListener(e -> dispose());
        add(btnCancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String subjectID = tfSubjectID.getText().trim();
        String subjectName = tfSubjectName.getText().trim();
        String subjectCode = tfSubjectCode.getText().trim();
        String description = taDescription.getText().trim();

        if (subjectID.isEmpty() || subjectName.isEmpty() || subjectCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields (Subject ID, Name, Code).", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410");

            String query = "INSERT INTO subjects (subject_id, subject_name, subject_code, description) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, subjectID);
            pst.setString(2, subjectName);
            pst.setString(3, subjectCode);
            pst.setString(4, description);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Subject added successfully.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add subject.");
            }

            con.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new AddSubjectDetails();
    }
}
