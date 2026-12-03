import javax.swing.*;
import java.awt.*;

public class OlympicRings extends JFrame {

    public OlympicRings() {
        setTitle("Olympic Rings");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(12)); 

        int r = 140; 

        //  (Blue, Black, Red)
        g2.setColor(Color.BLUE);
        g2.drawOval(150, 150, r, r);

        g2.setColor(Color.BLACK);
        g2.drawOval(310, 150, r, r);

        g2.setColor(Color.RED);
        g2.drawOval(470, 150, r, r);

        // (Yellow, Green) 
        g2.setColor(Color.YELLOW);
        g2.drawOval(230, 220, r, r);

        g2.setColor(Color.GREEN);
        g2.drawOval(390, 220, r, r);
    }

    public static void main(String[] args) {
        new OlympicRings();
    }
}