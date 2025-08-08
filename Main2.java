import javax.swing.*;
import java.awt.*;

 class Passwordfield {
     Passwordfield(){
         JFrame f= new JFrame();
         JLabel label= new JLabel("password:");
         JPasswordField pass= new JPasswordField("enter the password");
         label.setBounds(30,100,80,30);
         pass.setBounds(30,150,100,30);
         f.add(label);
         f.add(pass);
         label=new JLabel("this is another label from same labelname");
         f.add(label);
         f.setLayout(new FlowLayout());
         f.setVisible(true);
         f.setSize(420,420);

     }
 }


public class Main2 {
    public static void main(String[] args) {
    new Passwordfield();
    }
}
