import javax.swing.*;
import java.awt.*;

public class RobotFace extends JFrame {

    public RobotFace() {
        setTitle("Robot Face");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(5));

        //  head
        g2.setColor(Color.LIGHT_GRAY);
        g2.fillRect(300, 200, 300, 300);
        g2.setColor(Color.BLACK);
        g2.drawRect(300, 200, 300, 300);

        //  ears
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(260, 280, 40, 120); // Left ear
        g2.fillRect(600, 280, 40, 120); // Right ear

        //  eyes
        g2.setColor(Color.CYAN);
        g2.fillOval(360, 270, 60, 60);  // Left eye
        g2.fillOval(480, 270, 60, 60);  // Right eye
        g2.setColor(Color.BLACK);
        g2.drawOval(360, 270, 60, 60);
        g2.drawOval(480, 270, 60, 60);

        //  mouth
        g2.setColor(Color.BLACK);
        g2.drawLine(380, 420, 520, 420);

        //  antennas
        g2.drawLine(380, 200, 380, 120); // Left antenna
        g2.drawLine(520, 200, 520, 120); // Right antenna
    }

    public static void main(String args[]) {
        new RobotFace();
    }
}