import javax.swing.*;
import java.awt.*;

public class shepes extends JFrame {

    public shepes() {
        setTitle("Shapes Drawing");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(5));

        //  Line pieces 
        g2.setColor(Color.RED);
        g2.drawLine(100, 100, 100, 250); //  (Vertical)

        g2.setColor(Color.BLUE);
        g2.drawLine(150, 120, 300, 120); // (Horizontal)

        g2.setColor(Color.GREEN);
        g2.drawLine(150, 180, 300, 260); //  (Diagonal)

        //  Rectangle 
        g2.setColor(Color.MAGENTA);
        g2.drawRect(380, 100, 180, 110);

        //  Circle 
        g2.setColor(Color.ORANGE);
        g2.drawOval(100, 340, 140, 140);
		
		g2.setColor(Color.GREEN);
        g2.drawArc(50,50,300,200,0,180);

        //  Triangle 
        g2.setColor(Color.CYAN.darker());
        int[] xPoints = {420, 340, 500};
        int[] yPoints = {330, 480, 480};
        g2.drawPolygon(xPoints, yPoints, 3);
    }

    public static void main(String[] args) {
        new shepes();
    }
}