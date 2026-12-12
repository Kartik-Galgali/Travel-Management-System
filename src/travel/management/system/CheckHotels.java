package travel.management.system;

import java.awt.*;
import javax.swing.*;

public class CheckHotels extends JFrame implements Runnable{

    Thread t1;
    JLabel l1=null,l2=null,l3=null,l4=null,l5=null,l6=null,l7=null,l8=null,l9=null,l10=null;
    JLabel[] label=new JLabel[]{l1,l2,l3,l4,l5,l6,l7,l8,l9,l10};
    JLabel caption;
    String username;
    
    CheckHotels(String username) {
        this.username = username;
        
        setBounds(500, 200, 800, 600);
        setLayout(null);
        
        caption = new JLabel();
        caption.setBounds(50, 500, 1000, 70);
        caption.setFont(new Font("Tahoma", Font.PLAIN, 40));
        caption.setForeground(Color.WHITE);
        add(caption);
        
        ImageIcon i1=null,i2=null,i3=null,i4=null,i5=null,i6=null,i7=null,i8=null,i9=null,i10=null;
        ImageIcon[] image= new ImageIcon[]{i1,i2,i3,i4,i5,i6,i7,i8,i9,i10};
        
        Image j1=null,j2=null,j3=null,j4=null,j5=null,j6=null,j7=null,j8=null,j9=null,j10=null;
        Image[] jimage= new Image[]{j1,j2,j3,j4,j5,j6,j7,j8,j9,j10};
        
        for (int i = 0; i <= 9; i++) {
            image[i] = new ImageIcon(ClassLoader.getSystemResource("icons/hotel"+(i+1)+".jpg"));
            jimage[i] = image[i].getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
            image[i] = new ImageIcon(jimage[i]);
            label[i] = new JLabel(image[i]);
            label[i].setBounds(0, 0, 800, 600);
            add(label[i]);
        }
        
        t1 = new Thread(this);
        t1.start();
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new CheckHotels("");
    }

    @Override
    public void run() {
        String[] text = new String[]{"JW Marriott Hotel","Madarin Oriental Hotel","Four Seasons Hotel","Raddisson Blue Hotel","Classsio Hotel","The Bay Club Hotel","Breeze Blow Hotel","The Taj Hotel","Happy Morning Hotel","River View Hotel"};
        try {
            
            for (int i = 0; i <= 9; i++) {
                label[i].setVisible(true);
                caption.setText(text[i]);
                Thread.sleep(2500);
                label[i].setVisible(false);
            }
            setVisible(false);
            new Dashboard(username);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
