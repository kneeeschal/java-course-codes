import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

 class EventHandling extends JFrame implements FocusListener {
    private final JTextField tf1;
    private final JTextField tf2;

    public EventHandling() {
        setTitle("Focus Listener Example");
        setLayout(new GridLayout(2, 1));
        setSize(200, 200);

        tf1 = new JTextField();
        tf2 = new JTextField();

        add(tf1);
        add(tf2);

        tf1.addFocusListener(this);
        tf2.addFocusListener(this);

        setVisible(true);
    }
    @Override
    public void focusGained(FocusEvent e) {
        if (e.getSource() == tf1) {
            tf1.setBackground(Color.YELLOW);
        } else if (e.getSource() == tf2) {
            tf2.setBackground(Color.YELLOW);
        }
    }
        @Override
    public void focusLost(FocusEvent e) {
        if (e.getSource() == tf1) {
            tf1.setBackground(Color.WHITE);
        } else if (e.getSource() == tf2) {
            tf2.setBackground(Color.WHITE);
        }
    }

    public static void main(String[] args) {
        new EventHandling();
    }
}
