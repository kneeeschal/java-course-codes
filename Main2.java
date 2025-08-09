import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;

class ColorChooser_Example extends JFrame {
    ColorChooser_Example() {
        JColorChooser cc = new JColorChooser();
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Parent Frame");

        JPanel p = new JPanel();
        add(p);

        setVisible(true);
        Color c = cc.showDialog(this, "Select color", Color.red);
        p.setBackground(c);
    }

    public static void main(String[] args) {
        new ColorChooser_Example();
    }
}