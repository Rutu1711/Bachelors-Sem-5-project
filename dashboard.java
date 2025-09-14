import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class dashboard extends JFrame implements ActionListener {
    dashboard() {
        
        setSize(1340, 750);
        
        ImageIcon i1 = new ImageIcon("/Users/apple/Desktop/dashboard.jpg");
        Image i2 = i1.getImage().getScaledInstance(1340,750,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        
        JMenuBar mb = new JMenuBar();
        //Staff details
        JMenu staffDetails = new JMenu("Staff Details");
        staffDetails.setForeground(Color.BLUE);
        mb.add(staffDetails);
        
        JMenuItem addStaff = new JMenuItem("Add Staff"); 
        staffDetails.add(addStaff);
        addStaff.addActionListener(this);
        addStaff.setBackground(Color.WHITE);
        
        JMenuItem deleteStaff = new JMenuItem("Delete Staff");
        staffDetails.add(deleteStaff);
        deleteStaff.addActionListener(this);
        deleteStaff.setBackground(Color.WHITE);
        
        JMenuItem updateStaff = new JMenuItem("Update Staff");
        updateStaff.addActionListener(this);
        staffDetails.add(updateStaff);
        updateStaff.setBackground(Color.WHITE);
        
        //Student details
        JMenu studentDetails = new JMenu("Student Details");
        staffDetails.setForeground(Color.BLUE);
        mb.add(studentDetails);
        
        JMenuItem addStudent = new JMenuItem("Add Student");
        studentDetails.setBackground(Color.WHITE);
        addStudent.addActionListener(this);
        studentDetails.add(addStudent);
        
        JMenuItem deleteStudent = new JMenuItem("Delete Student");
        deleteStudent.addActionListener(this);
        studentDetails.add(deleteStudent);
        studentDetails.setBackground(Color.WHITE);
        
        JMenuItem updateStudent = new JMenuItem("Update Student");
        studentDetails.setBackground(Color.WHITE);
        updateStudent.addActionListener(this);
        studentDetails.add(updateStudent);
        
        
        //Examination
        JMenu examination = new JMenu("Examination");
        examination.setForeground(Color.BLUE);
        mb.add(examination);
        
        JMenuItem examinationDetails = new JMenuItem("Examination Details");
        examination.add(examinationDetails);
        examination.setBackground(Color.WHITE);
        
        JMenuItem enterMarks = new JMenuItem("Enter Marks");
        examination.add(enterMarks);
        enterMarks.addActionListener(this);
        examination.setBackground(Color.WHITE);
        
        //Utility
        JMenu utility = new JMenu("Utility");
        utility.setForeground(Color.BLUE);
        mb.add(utility);
        
        JMenuItem notepad = new JMenuItem("Notepad");
        notepad.addActionListener(this);
        utility.setForeground(Color.WHITE);
        utility.add(notepad);
        
        JMenuItem calculator = new JMenuItem("Calculator");
        calculator.addActionListener(this);
        calculator.setBackground(Color.WHITE);
        utility.add(calculator);
        
        JMenuItem browser = new JMenuItem("Browser");
        browser.addActionListener(this);
        browser.setBackground(Color.WHITE);
        utility.add(browser);
        
        //About
        JMenu About = new JMenu("About");
        About.setForeground(Color.BLUE);
        mb.add(About);
        
        JMenuItem ab = new JMenuItem("About");
        ab.setBackground(Color.WHITE);
        ab.addActionListener(this);
        About.add(ab);
        
        //Exit
        JMenu Exit = new JMenu("Exit");
        Exit.setForeground(Color.BLUE);
        mb.add(Exit);
        
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(this);
        exit.setBackground(Color.WHITE);
        Exit.add(exit);
        
        setJMenuBar(mb);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        String message = ae.getActionCommand();
        
        if (message.equals("Exit")) {
            setVisible(false);
        }
        else if (message.equals("Calculator")) {
            try {
                Runtime.getRuntime().exec("open -a Calculator");
            } catch(Exception e) {
                
            }
        }else if (message.equals("Notepad")) {
            try {
                Runtime.getRuntime().exec("open -a Notes");
            } catch(Exception e) {
                
            }
        }else if (message.equals("Browser")) {
            try {
                Runtime.getRuntime().exec("open -a Safari");
            }catch(Exception e) {
                
            }
        }else if (message.equals("Add Student")) {
            new addStudent();
            
        }else if (message.equals("Add Staff")) {
            new addStaff();
        }else if (message.equals("Update Student")) {
            new updateStudent();
        }else if (message.equals("Update Staff")) {
            new updateStaff();
        }else if (message.equals("Delete Student")) {
            new deleteStudent();
        }else if (message.equals("Delete Staff")) {
            new deleteStaff();
        }else if(message.equals("Enter Marks")) {
            new enterMarks();
        }else if(message.equals("About")) {
            new about();
        }
    }
    
    public static void main(String[]args) {
        new dashboard();
    }
} 