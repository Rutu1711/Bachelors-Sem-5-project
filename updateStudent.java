import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class updateStudent extends JFrame implements ActionListener {
    
    JTextField tfcourse;
    JLabel labelrollno;
    JTextField tfphone;
    JTextField tfemail;
    JButton Submit;
    JButton Cancel;
    Choice crollno;
    
   
    
    updateStudent() {
        
        setSize(900, 650);
        setLocation(350, 50);
        
        setLayout(null);
        
        //heading
        JLabel heading = new JLabel("Update Student Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 30));
        add(heading);
        
        //search student by roll no
        JLabel lblrollNoSearch = new JLabel("Select roll no");
        lblrollNoSearch.setBounds(50, 100, 150, 20);
        lblrollNoSearch.setFont(new Font("serif",Font.BOLD, 20));
        add(lblrollNoSearch);
        
        crollno = new Choice();
        crollno.setBounds(250, 100, 200, 20);
        add(crollno);
        
        try {
            connection c = new connection();
            ResultSet rs = c.s.executeQuery("select * from student");
            while(rs.next()) {
                crollno.add(rs.getString("rollno"));
                
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        
        
        //Student name
        JLabel lblname = new JLabel("Student Name");
        lblname.setBounds(50, 150, 150, 30);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblname);
        
        JLabel labelname = new JLabel();
        labelname.setFont(new Font("serif", Font.BOLD, 20));
        labelname.setBounds(200, 150, 150, 30);
        add(labelname);
        
        //Student roll no
        JLabel lblrollno = new JLabel("Roll No");
        lblrollno.setBounds(50, 200, 200, 30);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);
        
        labelrollno = new JLabel();
        labelrollno.setBounds(200, 200, 200, 30);
        labelrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(labelrollno); 
        
        //date of birth of student
        JLabel lbldateOfBirth = new JLabel("Date of birth");
        lbldateOfBirth.setBounds(50, 250, 200, 30);
        lbldateOfBirth.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldateOfBirth);
        
        JLabel dateChooserDateOfBirth = new JLabel();
        dateChooserDateOfBirth.setBounds(200, 250, 250, 30);
        add(dateChooserDateOfBirth);
        
        //mobile number of student
        JLabel lblmobileNo = new JLabel("Mobile No");
        lblmobileNo.setBounds(50, 300, 200, 30);
        lblmobileNo.setFont(new Font("serif", Font.BOLD, 20));
        add(lblmobileNo);
        
        tfphone = new JTextField();
        tfphone.setBounds(200, 300, 150, 30);
        add(tfphone);
        
        //email id
        JLabel lblemailId = new JLabel("Email Id");
        lblemailId.setBounds(50, 350, 200, 30);
        lblemailId.setFont(new Font("serif", Font.BOLD, 20));
        add(lblemailId);
        
        tfemail = new JTextField();
        tfemail.setBounds(200, 350, 200, 30);
        add(tfemail);
        
        //course selected by student
        JLabel lblcourseSelected = new JLabel("Course Selected");
        lblcourseSelected.setBounds(50, 400, 200, 30);
        lblcourseSelected.setFont(new Font("serif", Font.BOLD, 20));
        add(lblcourseSelected);
        
        
        
        tfcourse = new JTextField();
        tfcourse.setBounds(200, 400, 150, 30);
        add(tfcourse);
        
        try {
            connection c = new connection();
            String query = "select * from student where rollno = '"+crollno.getSelectedItem()+"'";
            ResultSet rs = c.s.executeQuery(query);
            while (rs.next()) {
                
                labelname.setText(rs.getString("Name"));
                dateChooserDateOfBirth.setText(rs.getString("DateofBirth"));
                tfphone.setText(rs.getString("MobileNo"));
                tfemail.setText(rs.getString("EmailId"));
                tfcourse.setText(rs.getString("CourseSelected"));
                labelrollno.setText(rs.getString("Rollno"));
                
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        crollno.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                try {
                    connection c = new connection();
                    String query = "select * from student where rollno = '"+crollno.getSelectedItem()+"'";
                    ResultSet rs = c.s.executeQuery(query);
                    while (rs.next()) {
                        labelname.setText(rs.getString("Name"));
                        dateChooserDateOfBirth.setText(rs.getString("DateofBirth"));
                        tfphone.setText(rs.getString("MobileNo"));
                        tfemail.setText(rs.getString("EmailId"));
                        tfcourse.setText(rs.getString("CourseSelected"));
                        labelrollno.setText(rs.getString("Rollno"));
                
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
            }
        });
        
        //Submit Button
        Submit = new JButton("Update");
        Submit.setBounds(250, 500, 120, 30);
        Submit.setBackground(Color.WHITE);
        Submit.setForeground(Color.BLACK);
        Submit.addActionListener(this);
        Submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(Submit);
        
        //Cancel Button
        Cancel = new JButton("Cancel");
        Cancel.setBounds(450, 500, 120, 30);
        Cancel.setBackground(Color.WHITE);
        Cancel.setForeground(Color.BLACK);
        Cancel.addActionListener(this);
        Cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(Cancel);
        
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Submit) {
            
            String rollno = labelrollno.getText();
            String mobileNo = tfphone.getText();
            String emailId = tfemail.getText();
            String courseSelected = tfcourse.getText();
            
            try {
                String query = "update student set MobileNo = '"+mobileNo+"' , EmailId = '"+emailId+"' , CourseSelected = '"+courseSelected+"' where rollno = '"+rollno+"'";
                connection c = new connection();
                
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Student details updated successfully.");
                setVisible(false);
                
            } catch(Exception e) {
                e.printStackTrace();
            }
            
        } else {
            setVisible(false);
        }
    }
    
    
    public static void main(String[]args) {
        new updateStudent();
    }
}

    
    

