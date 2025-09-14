import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;


public class addStaff extends JFrame implements ActionListener {
    JTextField tfname;
    JTextField tflname;
    JTextField tfmobileNo;
    JLabel labelemployeeId;
    JTextField tfemailId;
    JComboBox cqualification;
    JButton Submit;
    JButton Cancel;
    
    Random ran = new Random();
    int first2 = (int) (Math.random() * 90) + 10;
    
    addStaff() {
        
        
        setSize(900, 700);
        setLocation(350, 50);
        setLayout(null);
        
        JLabel heading = new JLabel("New Staff Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 30));
        add(heading);
        
        //First name
        JLabel lblfirstName = new JLabel("First Name");
        lblfirstName.setBounds(50, 150, 150, 30);
        lblfirstName.setFont(new Font("serif", Font.BOLD, 20));
        add(lblfirstName);
        
        tfname = new JTextField();
        tfname.setBounds(200, 150, 150, 30);
        add(tfname);
        
        //last name
        JLabel lbllastName = new JLabel("Last Name");
        lbllastName.setBounds(400, 150, 150, 30);
        lbllastName.setFont(new Font("serif", Font.BOLD, 20));
        add(lbllastName);
        
        tflname = new JTextField();
        tflname.setBounds(550, 150, 150, 30);
        add(tflname);
        
        //mobile no
        JLabel lblmobileNo = new JLabel("Mobile No");
        lblmobileNo.setBounds(50, 200, 150, 30);
        lblmobileNo.setFont(new Font("serif", Font.BOLD, 20));
        add(lblmobileNo);
        
        tfmobileNo = new JTextField();
        tfmobileNo.setBounds(200, 200, 150, 30);
        add(tfmobileNo);
        
        //employee id        
        JLabel lblemployeeId = new JLabel("Employee Id");
        lblemployeeId.setBounds(50, 250, 150, 30);
        lblemployeeId.setFont(new Font("serif", Font.BOLD, 20));
        add(lblemployeeId);
        
        labelemployeeId = new JLabel("40"+first2);
        labelemployeeId.setBounds(200, 250, 150, 30);
        add(labelemployeeId);
        
        //email id        
        JLabel lblemailId = new JLabel("Email Id");
        lblemailId.setBounds(50, 290, 150, 30);
        lblemailId.setFont(new Font("serif", Font.BOLD, 20));
        add(lblemailId);
        
        tfemailId = new JTextField();
        tfemailId.setBounds(200, 290, 500, 30);
        add(tfemailId);
        
        //educational qualification
        JLabel lblQualification = new JLabel("Qualification");
        lblQualification.setBounds(50, 330, 150, 30);
        lblQualification.setFont(new Font("serif", Font.BOLD, 20));
        add(lblQualification);
        
        String qualification [] = {"12th Pass","Graduate","Post Graduate"}; 
        
        cqualification = new JComboBox(qualification);
        cqualification.setBounds(200, 330, 150, 30);
        add(cqualification);
        
        //submit button
        Submit = new JButton("Submit");
        Submit.setBounds(250, 550, 120, 30);
        Submit.setBackground(Color.WHITE);
        Submit.setForeground(Color.BLACK);
        Submit.addActionListener(this);
        Submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(Submit);
        
        //cancel button
        Cancel = new JButton("Cancel");
        Cancel.setBounds(450, 550, 120, 30);
        Cancel.setBackground(Color.WHITE);
        Cancel.setForeground(Color.BLACK);
        Cancel.addActionListener(this);
        Cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(Cancel);
        
        
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Submit) {
            String fname = tfname.getText();
            String lname = tflname.getText();
            String mobileno = tfmobileNo.getText();
            String employeeid = labelemployeeId.getText();
            String emailId = tfemailId.getText();
            String qualification = (String) cqualification.getSelectedItem();
            
            try {
                String query = "insert into staff values('"+fname+"' , '"+lname+"' , '"+mobileno+"' , '"+employeeid+"' , '"+emailId+"' , '"+qualification+"')";
                connection c = new connection();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Staff details inserted successfully.");
                setVisible(false);
                
                
            } catch(Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }
    
    public  static void main(String[]args) {
        new addStaff();
    }
}
