package travel.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class About extends JFrame implements ActionListener{

    String username;
    JButton back;
    
    public About(String username) {
        this.username = username;
        
        setBounds(600, 200, 500, 550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel l1 = new JLabel("ABOUT");
        l1.setBounds(200, 10, 100, 40);
        l1.setForeground(Color.RED);
        l1.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(l1);
        
        String s = "About Projects\n\n" +

    "The objective of the Travel and Tourism Management System " +
    "project is to develop a system that automates the processes " +
    "and activities of a travel agency.\n\n" +

    "This application helps users access information related to " +
    "travel destinations with greater ease. Users can track their " +
    "travel information and manage their bookings through this " +
    "application.\n\n" +

    "Advantages of Project:\n" +
    "1. Gives accurate information.\n" +
    "2. Simplifies manual work.\n" +
    "3. Minimizes documentation-related work.\n" +
    "4. Provides up-to-date information.\n" +
    "5. Friendly environment by providing warning messages.\n" +
    "6. Traveler details can be provided.\n" +
    "7. Booking confirmation notification.";
        
        TextArea area = new TextArea(s, 10, 40, Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20, 100, 450, 300);
        add(area);
        
        back = new JButton("Back");
        back.setBounds(200, 420, 100, 25);
        back.addActionListener(this);
        add(back);
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new About("");
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            setVisible(false);
        }
    }
    
}
