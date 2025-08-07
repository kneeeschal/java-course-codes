import javax.swing.*;
import java.awt.*;


public class gridbaglayouteg {
    gridbaglayouteg() {
        JFrame f = new JFrame("grid bag layout");
        f.setVisible(true);
        f.setSize(420, 420);

        JButton b1 = new JButton("1");
        JButton b2 = new JButton("2");
        JButton b3 = new JButton("3");
        JButton b4 = new JButton("4");
        JButton b5 = new JButton("5");

        JPanel panel= new JPanel(new GridBagLayout());
        //or you can add layout using
        // "panel.setLayout(new GridBagLayout());" its same
        GridBagConstraints cst=new GridBagConstraints();

        //ading button 1 to the panel
        cst.fill= GridBagConstraints.HORIZONTAL;
        cst.gridx=0;
        cst.gridy=0;
        panel.add(b1,cst);

        //ADDING BUTTON 2 TOTHE PANEL
        cst.fill= GridBagConstraints.HORIZONTAL;
        cst.gridx=1;
        cst.gridy=0;
        panel.add(b2,cst);

        //adding button3 to the panel
        cst.gridx=2;
        cst.gridy=0;
        panel.add(b3,cst);

        //Adding button 4 to the panel
        cst.fill= GridBagConstraints.HORIZONTAL;
        cst.gridwidth=3;
        cst.gridx=0;
        cst.gridy=1;
        panel.add(b4,cst);


        //Adding button 5 to the panel
        cst.fill= GridBagConstraints.HORIZONTAL;
        cst.gridwidth=1;
        cst.gridx=2;
        cst.gridy=2;
        panel.add(b5,cst);

        f.getContentPane().add(panel);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public static void main(String[] args) {

        new gridbaglayouteg();
    }
}