package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class About extends JFrame implements ActionListener{
    
    About(){
        setBounds(400, 200, 500, 550);
        setLayout(null);
        getContentPane().setBackground(Color.white);
        
        JLabel l1 = new JLabel("ABOUT");
        l1.setBounds(200, 20, 150, 50);
        l1.setForeground(Color.red);
        l1.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(l1);
        
        String s = "About Project        \n"+
                "   \n" +
                "A Travel and Tourism Management System is a software application used to manage travel-related services efficiently.\n"+
                "\n"+
                "It helps in booking flights, hotels, tours, and transportation in one platform.\n"+
                "The system stores customer details, reservations, and payment records securely.\n"+
                "It improves communication between customers, travel agents, and service providers.\n"+
                "Automation reduces manual work and saves time.\n"+
                "Reports and analytics help in business decision-making.\n"+
                "It enhances customer satisfaction by providing quick services.\n"+
                "Overall, it makes tourism operations organized and reliable.\n";
        
        TextArea area = new TextArea(s, 10, 40, Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20, 100, 450, 300);
        add(area);
        
        JButton back = new JButton("Back");
        back.setBounds(200, 420, 100, 25);
        back.addActionListener(this);
        add(back);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
    }
    
    public static void main(String[] args){
        new About();
    }
    
}
