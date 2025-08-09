import javax.swing.*;
import java.awt.*;

 class Jmenueg{
     JMenu menu,submenu;
     JMenuItem m1,m2,m3,m4,m5;
     JRadioButtonMenuItem m6,m7;

     Jmenueg(){
         JFrame f= new JFrame("MENU EXAMPLE");
         JMenuBar mb=new JMenuBar();
         menu =new JMenu("MENU");
         submenu=new JMenu("submenu");
         m1=new JMenuItem("ITEM 1");
         m2=new JMenuItem("ITEM 2");
         m3=new JMenuItem("ITEM 3");
         m4=new JMenuItem("ITEM 4");
         m5=new JMenuItem("ITEM 5");
         m6=new JRadioButtonMenuItem("A)yes");
         m7=new JRadioButtonMenuItem("B)no");
         ButtonGroup bg= new ButtonGroup();
         bg.add(m6);
         bg.add(m7);
         submenu.add(m4);
         submenu.add(m5);
         menu.add(m1);
         menu.add(m2);
         menu.add(m3);
         menu.add(m6);
         menu.add(m7);

         mb.add(menu);

         f.setJMenuBar(mb);
         f.setVisible(true);
         f.setSize(420,420);
         f.setLayout(null);

     }
 }


public class Main2 {
    public static void main(String[] args) {

        new Jmenueg();
    }
}
