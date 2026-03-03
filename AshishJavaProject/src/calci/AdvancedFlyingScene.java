package calci;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;

public class AdvancedFlyingScene extends JPanel implements ActionListener {

    private int planeX = 0;
    private int planeY = 200;
    private int cloudX = 0;
    private int sunAngle = 0;

    private Timer timer;

    // Smoke particles
    private ArrayList<Point> smoke = new ArrayList<>();

    public AdvancedFlyingScene() {
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Anti-aliasing for smooth graphics
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Sky
        g2.setColor(new Color(135, 206, 250));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Sun with rotation effect
        g2.setColor(Color.YELLOW);
        g2.fillOval(600, 50, 80, 80);

        g2.setColor(Color.ORANGE);
        for (int i = 0; i < 12; i++) {
            int x = 640 + (int)(60 * Math.cos(Math.toRadians(sunAngle + i * 30)));
            int y = 90 + (int)(60 * Math.sin(Math.toRadians(sunAngle + i * 30)));
            g2.drawLine(640, 90, x, y);
        }

        // Mountains
        g2.setColor(new Color(34, 139, 34));
        int[] xPoints1 = {0, 200, 400};
        int[] yPoints1 = {300, 150, 300};
        g2.fillPolygon(xPoints1, yPoints1, 3);

        int[] xPoints2 = {300, 500, 700};
        int[] yPoints2 = {300, 130, 300};
        g2.fillPolygon(xPoints2, yPoints2, 3);

        // Clouds
        g2.setColor(Color.WHITE);
        drawCloud(g2, cloudX, 80);
        drawCloud(g2, cloudX + 300, 120);

        // Smoke
        g2.setColor(Color.LIGHT_GRAY);
        for (Point p : smoke) {
            g2.fillOval(p.x, p.y, 15, 15);
        }

        // Plane
        drawPlane(g2);
    }

    private void drawCloud(Graphics2D g2, int x, int y) {
        g2.fillOval(x, y, 60, 40);
        g2.fillOval(x + 20, y - 20, 70, 50);
        g2.fillOval(x + 50, y, 60, 40);
    }

    private void drawPlane(Graphics2D g2) {

        // Body
        g2.setColor(Color.RED);
        g2.fillRect(planeX, planeY, 120, 30);

        // Nose
        g2.fillOval(planeX + 100, planeY, 40, 30);

        // Wings
        g2.setColor(Color.BLUE);
        int[] xWingTop = {planeX + 40, planeX + 80, planeX + 60};
        int[] yWingTop = {planeY, planeY, planeY - 40};
        g2.fillPolygon(xWingTop, yWingTop, 3);

        int[] xWingBottom = {planeX + 40, planeX + 80, planeX + 60};
        int[] yWingBottom = {planeY + 30, planeY + 30, planeY + 70};
        g2.fillPolygon(xWingBottom, yWingBottom, 3);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Move plane diagonally
        planeX += 3;
        planeY -= 1;

        if (planeX > getWidth()) {
            planeX = -150;
            planeY = 200;
        }

        // Move clouds
        cloudX += 1;
        if (cloudX > getWidth()) {
            cloudX = -400;
        }

        // Rotate sun rays
        sunAngle += 5;

        // Add smoke particle
        smoke.add(new Point(planeX - 10, planeY + 10));

        // Remove old smoke
        Iterator<Point> iterator = smoke.iterator();
        while (iterator.hasNext()) {
            Point p = iterator.next();
            p.x -= 2;
            p.y += 1;
            if (p.x < 0) {
                iterator.remove();
            }
        }

        repaint();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Advanced Flying Aeroplane Scene");
        AdvancedFlyingScene panel = new AdvancedFlyingScene();

        frame.add(panel);
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}