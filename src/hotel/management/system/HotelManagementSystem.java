package hotel.management.system;

import javax.swing.*;
import java.awt.*;



public class HotelManagementSystem extends JFrame {
   

  HotelManagementSystem() {
      
      
      
      setLayout(null);
      
    ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/first.jpg"));
      JLabel label = new JLabel(i1);
      label.setBounds(0, 0, 1366, 565);
 add(label);
      
 JLabel text = new JLabel("HOTEL MANAGEMENT SYSTEM");
 text.setBounds(20, 430, 1000, 90);
 text.setFont(new Font("serif",Font.PLAIN, 50));
 text.setForeground(Color.yellow);
 label.add(text);
 
      
//      setSize(1366,565);
//      setLocation(0,100);
setBounds(0,100, 1366, 565);
      setVisible(true);
      
      int i=0;
   while(i<3) {
          text.setVisible(false);
          try {
              Thread.sleep(600);
              
          } catch (Exception e) {
              e.printStackTrace();
          }
         text.setVisible(true);  

          try {
              Thread.sleep(700);
              
          } catch (Exception e) {
              e.printStackTrace();
          }
   i++;
   if(i==3){
       setVisible(false);
   }
   }
   new Login().setVisible(true);  
 
  }
    
    public static void main(String[] args) {
           new HotelManagementSystem();
    }
    
}
