import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;
import java.sql.ResultSet;


public class updateStaff extends JFrame implements ActionListener {
    
    JLabel labelemployeeId;
    JTextField tfmobileNo;
    JTextField tfemailId;
    JTextField tfqualification;
    Choice cemployeeid;
    JButton Submit;
    JButton Cancel;
    
    updateStaff() {
        
        
        setSize(900, 700);
        setLocation(350, 50);
        setLayout(null);
        
        JLabel heading = new JLabel("Update Staff Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 30));
        add(heading);
        
        JLabel lblemployeeIdSearch = new JLabel("Select employee id");
        lblemployeeIdSearch.setBounds(50, 100, 250, 20);
        lblemployeeIdSearch.setFont(new Font("serif",Font.BOLD, 20));
        add(lblemployeeIdSearch);
        
        cemployeeid = new Choice();
        cemployeeid.setBounds(250, 100, 200, 20);
        add(cemployeeid);
        
        try {
            connection c = new connection();
            ResultSet rs = c.s.executeQuery("select * from staff");
            while(rs.next()) {
                cemployeeid.add(rs.getString("employee_id"));
                
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        
        //First name
        JLabel lblfirstName = new JLabel("First Name");
        lblfirstName.setBounds(50, 150, 150, 30);
        lblfirstName.setFont(new Font("serif", Font.BOLD, 20));
        add(lblfirstName);
        
        JLabel labelfname = new JLabel();
        labelfname.setBounds(200, 150, 150, 30);
        labelfname.setFont(new Font("serif", Font.BOLD, 20));
        add(labelfname);
        
        //last name
        JLabel lbllastName = new JLabel("Last Name");
        lbllastName.setBounds(400, 150, 150, 30);
        lbllastName.setFont(new Font("serif", Font.BOLD, 20));
        add(lbllastName);
        
        JLabel labellname = new JLabel();
        labellname.setBounds(550, 150, 150, 30);
        labellname.setFont(new Font("serif", Font.BOLD, 20));
        add(labellname);
        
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
        
        labelemployeeId = new JLabel();
        labelemployeeId.setBounds(200, 250, 150, 30);
        labelemployeeId.setFont(new Font("serif", Font.BOLD, 20));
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
        
        tfqualification = new JTextField();
        tfqualification.setBounds(200, 330, 150, 30);
        add(tfqualification);
        
        try {
            connection c = new connection();
            String query = "select * from staff where employee_id = '"+cemployeeid.getSelectedItem()+"'";
            ResultSet rs = c.s.executeQuery(query);
            while (rs.next()) {
                
                labelfname.setText(rs.getString("First_Name"));
                labellname.setText(rs.getString("Last_Name"));
                tfmobileNo.setText(rs.getString("Mobile_No"));
                tfemailId.setText(rs.getString("Email_Id"));
                tfqualification.setText(rs.getString("Qualification"));
                labelemployeeId.setText(rs.getString("employee_id"));
                
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        cemployeeid.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                try {
                    connection c = new connection();
                    String query = "select * from staff where employee_id = '"+cemployeeid.getSelectedItem()+"'";
                    ResultSet rs = c.s.executeQuery(query);
                    while (rs.next()) {
                        tfmobileNo.setText(rs.getString("MobileNo"));
                        tfemailId.setText(rs.getString("EmailId"));
                        tfqualification.setText(rs.getString("Qualification"));
                        labelemployeeId.setText(rs.getString("Employee Id"));
                
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
            }
        });
        
        //submit button
        Submit = new JButton("Update");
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
            
            
            String Mobile_No = tfmobileNo.getText();
            String employee_id = labelemployeeId.getText();
            String Email_Id = tfemailId.getText();
            String Qualification =  tfqualification.getText();
            
            try {
                String query = "UPDATE staff " +
               "SET Mobile_No = '" + Mobile_No + "', " +
               "Email_Id = '" + Email_Id + "', " +
               "Qualification = '" + Qualification + "' " +
               "WHERE employee_id = '" + employee_id + "';";
                connection c = new connection();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Staff details updated successfully.");
                setVisible(false);
                
                
            } catch(Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }
    
    public  static void main(String[]args) {
        new updateStaff();
    }
}
