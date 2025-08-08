import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.*;


public class Main2 {
    public static void main(String[] args) {

            JFrame frame = new JFrame("Image in JLabel");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Make sure image is in same folder as this .java file
        ImageIcon icon = new ImageIcon(Main2.class.getResource("/img.jpg"));
        Image scaledImage = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(scaledImage);

        JLabel label = new JLabel(resizedIcon);





            frame.add(label);
            frame.setSize(420,420);
            frame.setVisible(true);
    }
}
