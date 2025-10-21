import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

    JFrame frame = new JFrame("My firs GUI");
    frame.setSize(300,200);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JLabel label = new JLabel("Hello, Jaay");
    JLabel label2 = new JLabel("This is label #2");
    frame.add(label);

    frame.setVisible(true);
    }
}