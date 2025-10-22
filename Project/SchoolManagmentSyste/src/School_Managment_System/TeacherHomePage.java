package School_Managment_System;

import javax.swing.*;

import School_Management_System.AddFeeStructure;
import School_Management_System.UpdateStudentDetails;
import School_Management_System.ViewStudent;
import School_Management_System.ViewTeacherDetails;

import java.awt.*;
import java.awt.event.*;

public class TeacherHomePage extends JFrame implements ActionListener {

    private JLabel welcomeLabel;
    private JMenuBar menuBar;
    private JMenu menuAcademics, menuExit;
    private JMenuItem itemEnterMarks, itemViewMarks, itemLogout;

    private String teacherUsername;
	private String facultyUsername;

    public TeacherHomePage(String username) {
        this.teacherUsername = username;

        setTitle("School Management System - Teacher Home Page");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
      
        
        setContentPane(new JLabel(new ImageIcon("C:\\Project\\13.jpg")));
        setLayout(new BorderLayout());  

        
        welcomeLabel = new JLabel("Welcome Teacher ", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.WHITE);
        add(welcomeLabel, BorderLayout.NORTH);


    
        menuBar = new JMenuBar();

        
        JMenu menuStudents = new JMenu("Students");

        JMenuItem itemViewStudents = new JMenuItem("View Student Details");
        itemViewStudents.addActionListener(e -> new ViewStudent());
        menuStudents.add(itemViewStudents);

        JMenuItem itemMarkAttendance = new  JMenuItem("Mark Attendance");
        itemMarkAttendance.addActionListener(e -> new  MarkAttendance(username));
        menuStudents.add(itemMarkAttendance);
        
        JMenuItem itemUpdateStudent = new JMenuItem("Update Student Details");
        itemUpdateStudent.addActionListener(e -> new UpdateStudentDetails());
        menuStudents.add(itemUpdateStudent);

        JMenuItem itemShowResult = new JMenuItem("Show Result");
        itemShowResult.addActionListener(e -> new ShowStudentResult());
        menuStudents.add(itemShowResult);

        JMenuItem itemAddMarks = new JMenuItem("Add Marks");
        itemAddMarks.addActionListener(e -> new AddMarks());
        menuStudents.add(itemAddMarks);

        menuBar.add(menuStudents);

        //Teacher
        JMenu menuTeachers = new JMenu("Teachers");

        JMenuItem itemViewTeachers = new JMenuItem("View Teacher Details");
        itemViewTeachers.addActionListener(e -> new ViewTeacherDetails(facultyUsername, "Faculty"));
        menuTeachers.add(itemViewTeachers);

        menuBar.add(menuTeachers);

        //Subjects
        JMenu menuSubjects = new JMenu("Subjects");

        JMenuItem itemAddSubject = new JMenuItem("Add Subject");
        itemAddSubject.addActionListener(e -> new AddSubjectDetails());
        menuSubjects.add(itemAddSubject);

        menuBar.add(menuSubjects);

        // Fees 
        JMenu menuFees = new JMenu("Fees");

        JMenuItem itemAddFee = new JMenuItem("Add Fee Structure");
        itemAddFee.addActionListener(e -> new AddFeeStructure());
        menuFees.add(itemAddFee);

        menuBar.add(menuFees);

        
        setJMenuBar(menuBar);

       
        menuAcademics = new JMenu("Academics");
        itemEnterMarks = new JMenuItem("Enter Marks");
        itemViewMarks = new JMenuItem("View Marks");
        menuAcademics.add(itemEnterMarks);
        menuAcademics.add(itemViewMarks);

        
        menuExit = new JMenu("Exit");
        itemLogout = new JMenuItem("Logout");
        menuExit.add(itemLogout);

       
        menuBar.add(menuStudents);
        menuBar.add(menuAcademics);
        menuBar.add(menuExit);

        setJMenuBar(menuBar);

        // Action Listeners
        itemViewStudents.addActionListener(this);
        itemMarkAttendance.addActionListener(this);
        itemEnterMarks.addActionListener(this);
        itemViewMarks.addActionListener(this);
        itemLogout.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "View Student Details":
                new ViewStudent().setVisible(true);
                break;

            case "Mark Attendance":
                new MarkAttendance(teacherUsername).setVisible(true);
                break;

            case "Enter Marks":
                new EnterMarks(teacherUsername).setVisible(true);
                break;

            case "View Marks":
                new ViewMarks().setVisible(true);
                break;

            case "Logout":
                this.dispose();
                new LoginPage().setVisible(true);
                break;

            default:
                JOptionPane.showMessageDialog(this, "Feature not implemented yet.");
        }
    }

    public static void main(String[] args) {
        new TeacherHomePage("");
    }
}
