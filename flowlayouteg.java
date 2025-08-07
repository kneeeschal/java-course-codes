import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.FlowLayout;


public class flowlayouteg {
    flowlayouteg() {
        JFrame f = new JFrame("flow layout");
        f.setVisible(true);
        f.setSize(420, 420);

        JButton b1 = new JButton("1");
        JButton b2 = new JButton("2");
        JButton b3 = new JButton("3");
        JButton b4 = new JButton("4");
        JButton b5 = new JButton("5");
        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);
        f.add(b5);
        f.setLayout(new FlowLayout());


    }

    public static void main(String[] args) {
        new flowlayouteg();
    }
}
