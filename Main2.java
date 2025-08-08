import javax.swing.*;
import java.awt.*;

 class JCheckbox{
     JCheckbox(){
         JFrame f= new JFrame("checkbox");
         JLabel label=new JLabel("are you virgin?");
         f.add(label);
         f.setSize(420,420);
         f.setVisible(true);
         JCheckBox jcb=new JCheckBox("yes");
         f.add(jcb);
         jcb=new JCheckBox("no");
         f.add(jcb);
         jcb=new JCheckBox("fuck you!!");
         f.add(jcb);
         f.setLayout(new FlowLayout());

     }
 }


public class Main2 {
    public static void main(String[] args) {
new JCheckbox();
    }
}
