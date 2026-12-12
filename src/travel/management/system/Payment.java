package travel.management.system;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Payment extends JFrame implements ActionListener{

    JButton pay, back;
    String username;
    
    Payment(String username) {
        this.username = username;
        
        setBounds(500, 200, 800, 600);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/paytm.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        i1 = new ImageIcon(i2);
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 800, 600);
        add(image);
        
        pay = new JButton("Pay");
        pay.setBounds(420, 10, 80, 30);
        pay.addActionListener(this);
        image.add(pay);
        
        back = new JButton("Back");
        back.setBounds(520, 10, 80, 30);
        back.addActionListener(this);
        image.add(back);
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Payment("");
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == pay) {
            setVisible(false);
            new Paytm(username);
        } else if(ae.getSource()  == back) {
            setVisible(false);
            new Dashboard(username);
        }
    }
}
