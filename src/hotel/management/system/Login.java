package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {
    
JTextField uField, pField;
JButton login, cancel;
    
    Login() { 
        setLayout(null);
        
        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i1 = i.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        JLabel img = new JLabel(i2);
        img.setBounds(350, 10, 200, 200);
       add(img);
        
        JLabel user = new JLabel("Username");
    user.setBounds(40, 20, 100, 30);
          add(user);
       
        JLabel password = new JLabel("Password");
         password.setBounds(40, 70, 100, 30);
         add(password);
         
        uField =new JTextField();
        uField.setBounds(150, 20, 150, 30);
         add(uField);
         
        pField =new JTextField();
        pField.setBounds(150, 70, 150, 30);
         add(pField);
         
         login = new JButton("Login");
        login.setBounds(40, 150, 120, 30);
  login.setBackground(Color.BLACK);
  login.setForeground(Color.WHITE);
 login.addActionListener(this);
    add(login);
          
        cancel = new JButton("Cancel");
          cancel.setBounds(180, 150, 120, 30);
 cancel.setBackground(Color.BLACK);
  cancel.setForeground(Color.WHITE);
cancel.addActionListener(this);
        add(cancel);
        
        
         getContentPane().setBackground(Color.WHITE);
        setBounds(500,200,600, 300);
        setVisible(true); 
        }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == login) {
            setVisible(false);
            new Dashboard().setVisible(true);
        } else if(ae.getSource() == cancel) {
            setVisible(false);
         
    }
    }
  public static void main(String arg[]) {
     new Login(); 
  }  
}
