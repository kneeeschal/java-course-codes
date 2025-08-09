import javax.swing.*;
import java.awt.*;

 class JSlidereg extends JFrame{
     JSlidereg(){
        JSlider slider=new JSlider(JSlider.VERTICAL,0,100,50);
        slider.setMinorTickSpacing(2);
        slider.setMajorTickSpacing(10);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        JPanel panel= new JPanel();
        panel.add(slider);
        add(panel);
        pack();
        setVisible(true);
        setSize(420,420);

     }
 }


public class Main2 {
    public static void main(String[] args) {

        new JSlidereg();
    }
}
