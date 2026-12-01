package tutorials.threadControlAndAnimationInAWT;

import java.awt.*;
import java.util.Random;

public abstract class Ball implements Runnable {
    protected int x, y, vx, vy, speed;

    public static final Random RANDOM = new Random();

    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
        vx = RANDOM.nextInt(7)-3;
        vy = RANDOM.nextInt(7)-3;
        speed = 20 + RANDOM.nextInt(11);
    }

    public void draw(Graphics g) {
        g.fillOval(x-5, y-5, 10, 10);
    }

    public abstract boolean collidingX();
    public abstract boolean collidingY();

    public abstract void wakeUp();
}
