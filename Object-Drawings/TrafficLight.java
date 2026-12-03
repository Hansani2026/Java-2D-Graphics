import javax.swing.*;
import java.awt.*;

public class TrafficLight extends JFrame {

    public TrafficLight() {
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setStroke(new BasicStroke(5));

        // Traffic light body
        g2.setColor(Color.BLACK);
        g2.fillRect(300, 150, 150, 400);

        // Red light
        g2.setColor(Color.RED);
        g2.fillOval(335, 180, 80, 80);

        // Yellow light
        g2.setColor(Color.YELLOW);
        g2.fillOval(335, 300, 80, 80);

        // Green light
        g2.setColor(Color.GREEN);
        g2.fillOval(335, 420, 80, 80);
    }

    public static void main(String args[]) {
        TrafficLight frame = new TrafficLight();
        frame.setSize(900, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}