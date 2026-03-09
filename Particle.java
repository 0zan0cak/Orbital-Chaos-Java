
import java.awt.Color;
import java.util.Random;

public class Particle {

    public Vector2D pos;
    public Vector2D vel;
    public Vector2D acc;

    public Color color;
    public int size;
    public double mass;

    public Particle(double startX, double startY) {
        Random rand = new Random();
        pos = new Vector2D(startX, startY);
        acc = new Vector2D(0, 0);
        vel = new Vector2D((rand.nextDouble() - .5) * 4, (rand.nextDouble() - .5) * 4);
        size = rand.nextInt(7) + 2;
        mass = size;
    }

    public void applyForce(Vector2D force) {
        Vector2D f = new Vector2D(force.x, force.y);

        f.mult(1.0 / mass);
        acc.add(f);
    }

    public void update() {
        vel.add(acc);
        pos.add(vel);
        acc.mult(0);

        vel.mult(.99); // Little Friction

        double speed = vel.mag();

        int r = (int) Math.min(255, speed * 40);
        int g = (int) Math.max(0, 200 - (speed * 25));
        int b = (int) Math.max(0, 255 - (speed * 30));

        color = new Color(r, g, b);
    }
}
