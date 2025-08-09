import javax.swing.*;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.InputMethodEvent;
import java.awt.event.KeyEvent;

class mnemonicsaccelerators{

     mnemonicsaccelerators(){
         JFrame f= new JFrame("KEYBOARD MNEMONICS AND ACCELERATORS");
         JMenuBar mb= new JMenuBar();
         JMenu jmFile = new JMenu("File");
         jmFile.setMnemonic(KeyEvent.VK_F);

         JMenuItem jmiOpen = new JMenuItem("Open", KeyEvent.VK_O);
         jmiOpen.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));

         JMenuItem jmiClose = new JMenuItem("Close", KeyEvent.VK_C);
         jmiClose.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_DOWN_MASK));

         JMenuItem jmiSave = new JMenuItem("Save", KeyEvent.VK_S);
         jmiSave.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));

         JMenuItem jmiExit = new JMenuItem("Exit", KeyEvent.VK_E);
         jmiExit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.CTRL_DOWN_MASK));
            jmFile.add(jmiOpen);
         jmFile.add(jmiClose);
         jmFile.add(jmiSave);
         jmFile.add(jmiExit);
         mb.add(jmFile);
         f.setJMenuBar(mb);
         f.setVisible(true);
         f.setSize(420,420);

     }
 }


public class Main2 {
    public static void main(String[] args) {
    new mnemonicsaccelerators();

    }
}
