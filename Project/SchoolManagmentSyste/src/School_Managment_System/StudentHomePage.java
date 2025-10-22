package School_Managment_System;

import javax.swing.*;

import School_Management_System.ViewAttendance;
import School_Management_System.ViewStudent;

import java.awt.*;
import java.awt.event.*;

public class StudentHomePage extends JFrame implements ActionListener {

    private JLabel welcomeLabel;
    private JMenuBar menuBar;
    private JMenu menuDetails, menuUpdate, menuExit;
    private JMenuItem itemViewAttendance, itemViewMarks, itemUpdateProfile, itemLogout;

    private String studentUsername;

    public StudentHomePage(String username) {
        this.studentUsername = username;

        setTitle("School Management System - Student Home Page");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

       
        setContentPane(new JLabel(new ImageIcon("C:\\Project/12.jpg")));
        setLayout(new BorderLayout());

       
        welcomeLabel = new JLabel("Welcome Student ", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.black); 
        add(welcomeLabel, BorderLayout.NORTH);

        
        menuBar = new JMenuBar();

        // Students 
        JMenu menuStudents = new JMenu("Students");

        JMenuItem itemViewStudents = new JMenuItem("View Student Details");
        itemViewStudents.addActionListener(e -> new ViewStudent());
        menuStudents.add(itemViewStudents);

        JMenuItem itemViewFees = new JMenuItem("View Student Fees");
        itemViewFees.addActionListener(e -> new ViewStudentFee());
        menuStudents.add(itemViewFees);

        JMenuItem itemShowResult = new JMenuItem("Show Result");
        itemShowResult.addActionListener(e -> new ShowStudentResult());
        menuStudents.add(itemShowResult);

        // Details 
        menuDetails = new JMenu("Details");

        itemViewAttendance = new JMenuItem("View Attendance");
        itemViewAttendance.addActionListener(this);
        menuDetails.add(itemViewAttendance);

        itemViewMarks = new JMenuItem("View Marks");
        itemViewMarks.addActionListener(this);
        menuDetails.add(itemViewMarks);

        // Update 
        menuUpdate = new JMenu("Update");

        itemUpdateProfile = new JMenuItem("Update Profile");
        itemUpdateProfile.addActionListener(this);
        menuUpdate.add(itemUpdateProfile);

        // Exit 
        menuExit = new JMenu("Exit");

        itemLogout = new JMenuItem("Logout");
        itemLogout.addActionListener(this);
        menuExit.add(itemLogout);

        // Add Menus to MenuBar
        menuBar.add(menuStudents);
        menuBar.add(menuDetails);
        menuBar.add(menuUpdate);
        menuBar.add(menuExit);

        setJMenuBar(menuBar);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        switch (cmd) {
            case "View Attendance":
                new ViewAttendance(studentUsername).setVisible(true);
                break;

            case "View Marks":
                new ViewMarks().setVisible(true);
                break;

          

            case "Logout":
                this.dispose();
                new LoginPage().setVisible(true);
                break;

            default:
                JOptionPane.showMessageDialog(this, "Option not implemented yet.");
        }
    }

    // For testing
    public static void main(String[] args) {
        new StudentHomePage("");
    }
}
