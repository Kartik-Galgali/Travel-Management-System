package travel.management.system;

import java.awt.*;
import javax.swing.*;

public class Loading extends JFrame implements Runnable{

    JProgressBar bar;
    Thread t;
    String user;
    
    Loading(String user) {
        this.user = user;
        t = new Thread(this);
        
        setBounds(500, 200, 650, 400);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel text = new JLabel("Travel and Tourism Application");
        text.setBounds(50, 20, 600, 40);
        text.setForeground(Color.blue);
        text.setFont(new Font("Railway", Font.BOLD, 35));
        add(text);
        
        bar = new JProgressBar();
        bar.setBounds(150, 100, 300, 35);
        bar.setStringPainted(true);
        add(bar);
        
        JLabel loading = new JLabel("Loading, Please wait...");
        loading.setBounds(230, 140, 150, 30);
        loading.setForeground(Color.red);
        loading.setFont(new Font("Railway", Font.BOLD, 16));
        add(loading);
        
        JLabel username = new JLabel("Welcome "+this.user);
        username.setBounds(20, 310, 400, 40);
        username.setForeground(Color.red);
        username.setFont(new Font("Railway", Font.BOLD, 16));
        add(username);
        
        t.start();
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Loading("");
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 101; i++) {
                int max = bar.getMaximum();
                int value = bar.getValue();
                
                if(value<max){
                    bar.setValue(bar.getValue() + 1);
                }
                else{
                    setVisible(false);
                    new Dashboard(this.user);
                }
                Thread.sleep(50);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
