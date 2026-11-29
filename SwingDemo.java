import javax.swing.*;

class SwingDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("My Window");
        JButton b = new JButton("Click");

        f.add(b);

        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}