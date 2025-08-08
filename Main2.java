import javax.swing.*;
import java.awt.*;

 class Textfield extends JFrame{
     Textfield() {
         JTextField txt = new JTextField(20);
         add(txt);
         setLayout(new FlowLayout());
         setDefaultCloseOperation(EXIT_ON_CLOSE);
         setSize(420,420);
         setVisible(true);
     }
 }


public class Main2 {
    public static void main(String[] args) {
    new Textfield();
    }
}
