import javax.swing.JButton;
import javax.swing.JFrame;

import java.awt.BorderLayout;


 public class BorderLayouteg {
    BorderLayouteg() {
        JFrame f = new JFrame();
        f.setVisible(true);
        f.setSize(420, 420);

        JButton b1 = new JButton("NORTH");
        JButton b2 = new JButton("SOUTH");
        JButton b3 = new JButton("EAST");
        JButton b4 = new JButton("WEST");
        JButton b5 = new JButton("CENTER");
        f.setLayout(new BorderLayout(10,10));
        f.add(b1, BorderLayout.NORTH);
        f.add(b2, BorderLayout.SOUTH);
        f.add(b3, BorderLayout.EAST);
        f.add(b4, BorderLayout.WEST);
        f.add(b5, BorderLayout.CENTER);


    }

    public static void main(String[] args) {
        new BorderLayouteg();
    }
}
