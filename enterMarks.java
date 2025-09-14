import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class enterMarks extends JFrame implements ActionListener {
    Choice crollno;
    JComboBox cbcourse;
    JTextField tfentermarks;
    JButton Submit;
    JButton Cancel;
    
    enterMarks() {
        
        setSize(1000, 500);
        setLocation(300, 150);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading = new JLabel("Enter marks of Student");
        heading.setBounds(310, 0, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 30));
        add(heading);
        
        
        JLabel lblrollNoSearch = new JLabel("Select roll no");
        lblrollNoSearch.setBounds(50, 70, 150, 20);
        lblrollNoSearch.setFont(new Font("serif",Font.BOLD, 20));
        add(lblrollNoSearch);
        
        crollno = new Choice();
        crollno.setBounds(200, 70, 150, 20);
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
        
        JLabel lblcourse = new JLabel("Select course");
        lblcourse.setBounds(50, 110, 150, 20);
        lblcourse.setFont(new Font("serif",Font.BOLD, 20));
        add(lblcourse);
        
        String course[] = {"Python","Java","C++","Web Development"};
        
        cbcourse = new JComboBox(course);
        cbcourse.setBounds(200, 112, 150, 20);
        cbcourse.setBackground(Color.WHITE);
        add(cbcourse);
        
        JLabel lblenterMarks = new JLabel("Enter Marks");
        lblenterMarks.setBounds(50, 150, 200, 20);
        lblenterMarks.setFont(new Font("serif",Font.BOLD, 20));
        add(lblenterMarks);
        
        tfentermarks = new JTextField();
        tfentermarks.setBounds(200, 150, 200, 20);
        add(tfentermarks);
        
        //Enter Marks button 
        Submit = new JButton("Submit");
        Submit.setBounds(70, 360, 150, 25);
        Submit.setBackground(Color.WHITE);
        Submit.setForeground(Color.BLACK);
        Submit.addActionListener(this);
        Submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(Submit);
        
        //Cancel Button
        Cancel = new JButton("Cancel");
        Cancel.setBounds(280, 360, 150, 25);
        Cancel.setBackground(Color.WHITE);
        Cancel.setForeground(Color.BLACK);
        Cancel.addActionListener(this);
        Cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(Cancel);
        
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == Submit) {
            try {
                connection c = new connection();
                
                String query1 = "insert into python values('"+crollno.getSelectedItem()+"','"+cbcourse.getSelectedItem()+"')";
                
                
                c.s.executeQuery(query1);
                
                JOptionPane.showMessageDialog(null, "Marks inserted successfully");
                setVisible(false);
            } catch(Exception e) {
                e.printStackTrace();
            }
            
        } else {
            setVisible(false);
        }
    }    
    public static void main(String[]args) {
        new enterMarks();
    }
}
