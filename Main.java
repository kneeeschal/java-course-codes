
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // Create the frame (window)
        JFrame frame = new JFrame();
                frame.setTitle("this is my first swing app");
        frame.setSize(420,420);//set frame size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE );//on pressing 'x' button the window closes
        frame.setResizable(false);//but doesn't minimize
        frame.setVisible(true);//making the frame  visible
        ImageIcon image= new ImageIcon("dice.png");
        frame.setIconImage(image.getImage());
        frame.getContentPane().setBackground(new Color(136,136,136));
    }
}

