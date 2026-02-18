import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.math.*;
import java.util.*;

public class example {
    public static void main(String[] args) {

        for (int i = 0; i < 500; i++) {

            JFrame f = new JFrame("Exmp");
            f.setLayout(null);
            f.setSize(1000, 500);
            f.setVisible(true);

            Random rand = new Random();
            int x = rand.nextInt(800);
            int y = rand.nextInt(500);
            f.setLocation(x, y);

            JLabel lb = new JLabel("KIIT");
            lb.setBounds(50, 50, 100, 40);
            lb.setToolTipText("Click button to change text");

            JButton b = new JButton("button");
            b.setBounds(50, 100, 100, 40);
            b.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (lb.getText().equals("KIIT"))
                        lb.setText("Welcome");
                    else
                        lb.setText("KIIT");
                }
            });

            f.add(lb);
            f.add(b);
        }

    }

}
