
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class OrbitalSimulation extends JPanel implements ActionListener, MouseMotionListener, MouseListener {

    private ArrayList<Particle> particles;
    private Vector2D blackHole;
    private boolean isMousePressed = false;
    private Timer timer;

    private final int PARTICLE_COUNT = 500;

    public OrbitalSimulation() {
        setBackground(Color.BLACK);

        particles = new ArrayList<>();
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            particles.add(new Particle(400, 300)); // Start Point
        }

        blackHole = new Vector2D(400, 300);

        addMouseMotionListener(this);
        addMouseListener(this);

        timer = new Timer(16, this); // ~60 FPS
        timer.start();
    }

    public void applyGravity(Particle p) {
        Vector2D dir = Vector2D.sub(blackHole, p.pos);
        double distance = dir.mag();
        if (distance < 5) {
            distance = 5;
        } else if (distance > 50) {
            distance = 50;
        }

        dir.normalize();

        double strength = 200 / (distance * distance);
        dir.mult(strength);
        p.applyForce(dir);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (Particle p : particles) {
            if (isMousePressed) {
                applyGravity(p);
            }
            p.update();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(new Color(0, 0, 0, 40));
        g2d.fillRect(0, 0, getWidth(), getHeight());

        for (Particle p : particles) {
            g2d.setColor(p.color);
            g2d.fillOval((int) p.pos.x, (int) p.pos.y, p.size, p.size);
        }

        if (isMousePressed) {
            g2d.setColor(Color.RED);
            g2d.drawOval((int) blackHole.x - 10, (int) blackHole.y - 10, 20, 20);
        }
    }

    // --- Mouse Controllers ---
    @Override
    public void mouseDragged(MouseEvent e) {
        blackHole.x = e.getX();
        blackHole.y = e.getY();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        isMousePressed = true;
        blackHole.x = e.getX();
        blackHole.y = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        isMousePressed = false;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Orbital Chaos");
        OrbitalSimulation sim = new OrbitalSimulation();
        frame.add(sim);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
