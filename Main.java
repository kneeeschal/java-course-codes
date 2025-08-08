import javax.swing.JFrame;
import javax.swing.JLabel;

public class Main {
    public static void main(String[] args) {
        JFrame f= new JFrame("this is JLabel example");
        JLabel j1,j2;
        j1= new JLabel("label 1");
        j1.setBounds(50,50,100,30);
        j2= new JLabel("label 2");
        j2.setBounds(50,100,100,30);
        f.add(j1);
        f.add(j2);
        f.setSize(300,300);
        f.setVisible(true);
    }
}
