import javax.swing.*;
import java.awt.*;

class ButtonDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Button Demo");

        JButton b1 = new JButton("Yes");
        JButton b2 = new JButton("No");
        JButton b3 = new JButton("Close");

        JLabel l = new JLabel("Press Yes or No");

        f.setLayout(new FlowLayout());

        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(l);

        b1.addActionListener(e -> l.setText("Button Yes is pressed"));
        b2.addActionListener(e -> l.setText("Button No is pressed"));
        b3.addActionListener(e -> f.dispose());

        f.setSize(400, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}