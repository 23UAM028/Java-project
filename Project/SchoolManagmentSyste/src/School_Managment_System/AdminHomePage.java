package School_Managment_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import School_Management_System.*;

public class AdminHomePage extends JFrame implements ActionListener {

    private JLabel welcomeLabel;
    private JMenu menuManage, menuReports, menuExit;
    private JMenuItem itemStudents, itemTeachers, itemAttendanceReport, itemLogout;
    private String adminUsername;

    public AdminHomePage(String username) {
        this.adminUsername = username;

        setTitle("School Management System - Admin Home Page");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

      
        //Background image
        ImageIcon bgIcon = new ImageIcon("C:\\Users\\dhana\\Downloads/11.jpg");  
        Image bgImg = bgIcon.getImage().getScaledInstance(1000, 650, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(bgImg));
        background.setBounds(0, 0, 1000, 650);

       
        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setLayout(null);

        
        JPanel foregroundPanel = new JPanel(new BorderLayout());
        foregroundPanel.setOpaque(false);
        foregroundPanel.setBounds(0, 0, 1000, 650);

        //  Welcome Label 
        welcomeLabel = new JLabel("Welcome Admin " , JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 26));
        welcomeLabel.setForeground(Color.white);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        foregroundPanel.add(welcomeLabel, BorderLayout.NORTH);

     
        layeredPane.add(background, Integer.valueOf(0));         
        layeredPane.add(foregroundPanel, Integer.valueOf(1));   

        setContentPane(layeredPane);

        new JMenuBar();

    
        JMenuBar menuBar = new JMenuBar();

        // Class Management 
        JMenu menuClass = new JMenu("Class");
        JMenuItem itemUpdateClass = new JMenuItem("Update Class");
        itemUpdateClass.addActionListener(e -> new UpdateClassDetails());
        menuClass.add(itemUpdateClass);
        menuBar.add(menuClass);

        // Teachers Menu
        JMenu menuTeachers = new JMenu("Teachers");
        JMenuItem itemUpdateTeacher = new JMenuItem("Update Teacher");
        itemUpdateTeacher.addActionListener(e -> new UpdateTeacherDetails());
        menuTeachers.add(itemUpdateTeacher);
        menuBar.add(menuTeachers);

        //  Students Menu 
        JMenu menuStudents = new JMenu("Students");

        JMenuItem itemUpdateStudent = new JMenuItem("Update Student");
        itemUpdateStudent.addActionListener(e -> new UpdateStudentDetails());
        menuStudents.add(itemUpdateStudent);

        JMenuItem itemSubmitStudentFee = new JMenuItem("Submit Student Fee");
        itemSubmitStudentFee.addActionListener(e -> new SubmitStudentFee());
        menuStudents.add(itemSubmitStudentFee);

        JMenuItem itemViewStudentFees = new JMenuItem("View Student Fees");
        itemViewStudentFees.addActionListener(e -> new ViewStudentFee());
        menuStudents.add(itemViewStudentFees);

        menuBar.add(menuStudents);
        
        JMenuItem itemAddMarks = new JMenuItem("Add Marks");
        itemAddMarks.addActionListener(e -> new AddMarks());
        menuStudents.add(itemAddMarks);

        //  Subjects Menu 
        JMenu menuSubjects = new JMenu("Subjects");
        JMenuItem itemAddSubject = new JMenuItem("Add Subject");
        itemAddSubject.addActionListener(e -> new AddSubjectDetails());
        menuSubjects.add(itemAddSubject);
        menuBar.add(menuSubjects);

        //  Marks Menu 
        JMenu menuMarks = new JMenu("Marks");

        JMenuItem itemViewMarks = new JMenuItem("View Marks");
        itemViewMarks.addActionListener(e -> new ViewMarks());
        menuMarks.add(itemViewMarks);

        JMenuItem itemShowResult = new JMenuItem("Show Result");
        itemShowResult.addActionListener(e -> new ShowStudentResult());
        menuMarks.add(itemShowResult);

        menuBar.add(menuMarks);

        // Fees Menu 
        JMenu menuFees = new JMenu("Fees");
        JMenuItem itemAddFeeStructure = new JMenuItem("Add Fee Structure");
        itemAddFeeStructure.addActionListener(e -> new AddFeeStructure());
        menuFees.add(itemAddFeeStructure);
        menuBar.add(menuFees);

        //  Set Menu Bar to Frame 
        setJMenuBar(menuBar);


        //  Dropdown Menus 
        menuManage = new JMenu("Manage");
        itemStudents = new JMenuItem("Student Details");
        itemStudents.addActionListener(this);
        itemTeachers = new JMenuItem("Teacher Details");
        itemTeachers.addActionListener(this);
        menuManage.add(itemStudents);
        menuManage.add(itemTeachers);
        menuBar.add(menuManage);

        menuReports = new JMenu("Reports");
        itemAttendanceReport = new JMenuItem("Attendance Report");
        itemAttendanceReport.addActionListener(this);
        menuReports.add(itemAttendanceReport);
        menuBar.add(menuReports);

        menuExit = new JMenu("Exit");
        itemLogout = new JMenuItem("Logout");
        itemLogout.addActionListener(this);
        menuExit.add(itemLogout);
        menuBar.add(menuExit);

        setJMenuBar(menuBar);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "Student Details":
                new ViewStudent().setVisible(true);
                break;

            case "Teacher Details":
                new ViewTeacherDetails(adminUsername, "Admin").setVisible(true);
                break;

            case "Attendance Report":
                new ViewAttendance("Admin").setVisible(true);
                break;

            case "Logout":
                this.dispose();
                new LoginPage().setVisible(true);
                break;

            default:
                JOptionPane.showMessageDialog(this, "Unknown action: " + command);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminHomePage(""));
    }
}
