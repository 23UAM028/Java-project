package School_Managment_System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage extends JFrame implements ActionListener {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;
    private JButton btnLogin, btnExit; 

    
    public LoginPage() {
        setTitle("School Management System - Login");
        setSize(600, 400);  
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // Light background
     

        JLabel title = new JLabel("Login to Your Account", JLabel.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 30));
        title.setBounds(100, 30, 400, 40);
        add(title);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 18));
        lblUsername.setBounds(100, 100, 120, 30);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 18));
        txtUsername.setBounds(230, 100, 250, 30);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 18));
        lblPassword.setBounds(100, 150, 120, 30);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 18));
        txtPassword.setBounds(230, 150, 250, 30);
        add(txtPassword);

        JLabel lblRole = new JLabel("Role:");
        lblRole.setFont(new Font("Arial", Font.PLAIN, 18));
        lblRole.setBounds(100, 200, 120, 30);
        add(lblRole);

        cmbRole = new JComboBox<>(new String[]{"Admin", "Teacher", "Student"});
        cmbRole.setFont(new Font("Arial", Font.PLAIN, 18));
        cmbRole.setBounds(230, 200, 250, 30);
        add(cmbRole);

        btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 18));
        btnLogin.setBounds(150, 270, 120, 40);
        btnLogin.addActionListener(this);
        add(btnLogin);

        btnExit = new JButton("Exit");
        btnExit.setFont(new Font("Arial", Font.BOLD, 18));
        btnExit.setBounds(310, 270, 120, 40);
        btnExit.addActionListener(e -> System.exit(0));
        add(btnExit);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String username = txtUsername.getText().trim();
        String password = String.valueOf(txtPassword.getPassword());
        String role = cmbRole.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password.");
            return;
        }

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/school_db", "root", "dikshant@1410")) {

            String sql = "SELECT * FROM users WHERE username=? AND password=? AND LOWER(role)=LOWER(?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            pst.setString(3, role);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login successful as " + role);

                switch (role) {
                    case "Admin":
                        new AdminHomePage(username).setVisible(true);
                        break;
                    case "Teacher":
                        new TeacherHomePage(username).setVisible(true);
                        break;
                    case "Student":
                        new StudentHomePage(username).setVisible(true);
                        break;
                }

                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
