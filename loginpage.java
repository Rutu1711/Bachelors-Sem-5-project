

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class loginpage extends JFrame implements ActionListener{
    
    JButton login, Cancel;
    JTextField tfusername, tfpassword;
    
    loginpage() {
        getContentPane().setBackground(Color.white);
        setLayout(null);
        
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(40, 20, 100, 20);
        add(lblusername);
        
        tfusername = new JTextField();
        tfusername.setBounds(150, 20, 150, 20);
        add(tfusername);
        
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(40, 70, 100, 20);
        add(lblpassword);
        
        tfpassword = new JPasswordField();
        tfpassword.setBounds(150, 70, 150, 20);
        add(tfpassword);
        
        login = new JButton("Login");
        login.setBounds(40, 140, 120, 30);
        login.setBackground(Color.WHITE);
        login.setForeground(Color.BLACK);
        login.addActionListener(this);
        login.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(login);
        
        Cancel = new JButton("Cancel");
        Cancel.setBounds(180, 140, 120, 30);
        Cancel.setBackground(Color.WHITE);
        Cancel.setForeground(Color.BLACK);
        Cancel.addActionListener(this);
        Cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(Cancel);
        
        setSize(600, 300);
        setLocation(500, 250);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == login) {
            String username = tfusername.getText();
            String password = tfpassword.getText();
            
            String query = "select * from login where username='"+username+ "' and password='"+password+"'";
            
            try {
                connection c = new connection();
                ResultSet rs = c.s.executeQuery(query);
                
                if (rs.next()) {
                    setVisible(false);
                    new dashboard();
                    
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password!");
                    setVisible(false);
                }
                
            } catch(Exception e) {
                e.printStackTrace();
            }
            
        }else if(ae.getSource() == Cancel) {
            setVisible(false);
        }
        
    }
    public static void main(String[]args){
        new loginpage();
    }
}

