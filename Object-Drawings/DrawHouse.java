import javax.swing.*;
import java.awt.*;

public class DrawHouse extends JFrame {

    public DrawHouse() {
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setStroke(new BasicStroke(5));

        // House body
        g2.setColor(Color.GREEN);
        g2.fillRect(200, 300, 300, 250);
		
		// Black Border
		g2.setColor(Color.BLACK);
		g2.drawRect(200, 300, 300, 250);

        // Roof
		g2.setColor(Color.RED);
		int x[] = {200, 350, 500};
		int y[] = {300, 150, 300};

		g2.fillPolygon(x, y, 3);

		// Roof Border
		g2.setColor(Color.BLACK);
		g2.drawLine(200, 300, 350, 150);
		g2.drawLine(350, 150, 500, 300);
		g2.drawLine(200, 300, 500, 300);

        // Door
        g2.setColor(Color.BLUE);
        g2.fillRect(320, 420, 70, 130);

        // First window
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(220, 340, 60, 60);

        // Second window
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(420, 340, 60, 60);
    }

    public static void main(String args[]) {
        DrawHouse frame = new DrawHouse();
        frame.setSize(900, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}