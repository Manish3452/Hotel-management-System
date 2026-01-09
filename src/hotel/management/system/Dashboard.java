package hotel.management.system;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    
    JButton reception, admin;
    
    Dashboard() {
        
          setLayout(null);
          
        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
        JLabel img = new JLabel(i);
        img.setBounds(0, 0, 1600, 1000);
        add(img);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/Reception.png"));
        Image r = i1.getImage().getScaledInstance(150, 150, Image.SCALE_DEFAULT);
        ImageIcon r1 = new ImageIcon(r);
        JLabel recp  = new JLabel(r1);
        recp.setBounds(390, 270, 150, 150);
        img.add(recp);
        
          ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("icon/"));
            Image a = i2.getImage().getScaledInstance(150, 150, Image.SCALE_DEFAULT);
        ImageIcon a1 = new ImageIcon(a);
        JLabel ad = new JLabel(a1);
        ad.setBounds(790, 270, 150, 150);
        img.add(ad);
        
        reception = new JButton("RECEPTION");
        reception.setBounds(400, 430, 120, 30);
        reception.setBackground(Color.orange);
        reception.setForeground(Color.white);
        img.add(reception);
        
        
        admin = new JButton("ADMIN");
        admin.setBounds(800, 430, 120, 30);
        admin.setBackground(Color.orange);
        admin.setForeground(Color.white);
        img.add(admin);
      
      
        setBounds(0, 0, 1600, 1000);
        setVisible(true);
         
        
    }
    
public static void main(String args[]) {
     new Dashboard();
}
}


