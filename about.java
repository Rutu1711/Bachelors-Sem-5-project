import javax.swing.*;
import java.awt.*;

public class about extends JFrame {
    
    about() {
        setSize(700, 500);
        setLocation(400, 150);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel heading = new JLabel("<html>Course<br/> Management System</html>");
        heading.setBounds(70, 20, 300, 130);
        Font font = new Font("Tahoma", Font.BOLD, 30);
        heading.setFont(font);
        add(heading);
        
        JLabel name = new JLabel("Developed By : Rutuparna Rane");
        name.setBounds(70, 220, 550, 40);
        name.setFont(new Font("Tahoma", Font.BOLD, 30));
        add(name);
        
        JLabel Class = new JLabel("Class : TYCS-A");
        Class.setBounds(70, 300, 550, 40);
        Class.setFont(new Font("Tahoma", Font.PLAIN, 30));
        add(Class);
        
        JLabel rollNo = new JLabel("Roll No : 064");
        rollNo.setBounds(70, 340, 550, 40);
        rollNo.setFont(new Font("Tahoma", Font.PLAIN, 30));
        add(rollNo);
        
        setLayout(null);
        setVisible(true);
    }
    
    
    public static void main(String[]args) {
        new about();
    }
}
