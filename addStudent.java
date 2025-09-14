import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class addStudent  extends JFrame implements ActionListener {
    
    JTextField tfname;
    JLabel labelrollno;
    JDateChooser dateChooserDateOfBirth;
    JTextField tfphone;
    JTextField tfemail;
    JComboBox ccourse;
    JButton Submit;
    JButton Cancel;
    
    //Generating random roll no
    Random ran = new Random();
    int first2 = (int) (Math.random() * 90) + 10;//two digit roll no
    
    addStudent() {
        
        setSize(900, 700);
        setLocation(350, 50);
        
        setLayout(null);
        
        //heading
        JLabel heading = new JLabel("New Student Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 30));
        add(heading);
        
        //Student name
        JLabel lblname = new JLabel("Student Name");
        lblname.setBounds(50, 150, 150, 30);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(200, 150, 150, 30);
        add(tfname);
        
        //Student roll no
        JLabel lblrollno = new JLabel("Roll No");
        lblrollno.setBounds(50, 200, 200, 30);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);
        
        labelrollno = new JLabel("10" +first2);
        labelrollno.setBounds(200, 200, 200, 30);
        labelrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(labelrollno); 
        
        //date of birth of student
        JLabel lbldateOfBirth = new JLabel("Date of birth");
        lbldateOfBirth.setBounds(50, 250, 200, 30);
        lbldateOfBirth.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldateOfBirth);
        
        dateChooserDateOfBirth = new JDateChooser();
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
        
        String course [] = {"Python","Java","C++","Web Development"}; 
        
        ccourse = new JComboBox(course);
        ccourse.setBounds(200, 400, 150, 30);
        add(ccourse);
        
        //Submit Button
        Submit = new JButton("Submit");
        Submit.setBounds(250, 550, 120, 30);
        Submit.setBackground(Color.WHITE);
        Submit.setForeground(Color.BLACK);
        Submit.addActionListener(this);
        Submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(Submit);
        
        //Cancel Button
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
            
            String name = tfname.getText();
            String rollno = labelrollno.getText();
            String dob = ((JTextField) dateChooserDateOfBirth.getDateEditor().getUiComponent()).getText();
            String mobileNo = tfphone.getText();
            String emailId = tfemail.getText();
            String courseSelected = (String) ccourse.getSelectedItem();
            
            try {
                String query = "insert into student values('"+name+"' , '"+rollno+"' , '"+dob+"' , '"+mobileNo+"' , '"+emailId+"' , '"+courseSelected+"')";
                connection c = new connection();
                
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Student details inserted successfully.");
                setVisible(false);
                
            } catch(Exception e) {
                e.printStackTrace();
            }
            
        } else {
            setVisible(false);
        }
    }
    
    
    public static void main(String[]args) {
        new addStudent();
    }
}
