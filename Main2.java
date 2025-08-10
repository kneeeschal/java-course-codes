import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


class ActionEventHandling extends JFrame {
    ActionEventHandling(){
        JButton b= new JButton("click here");
        b.setBounds(90,140,200,200);
        JTextField tf= new JTextField(10);
        tf.setBounds(60,50,170,20);
        b.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tf.setText("hello");
            }
        });
        add(b);
        add(tf);
        setSize(420,420);
        setLayout(null);
        setVisible(true);
    }
    public static  void  main(String[] args){
        new ActionEventHandling();
    }


    }
