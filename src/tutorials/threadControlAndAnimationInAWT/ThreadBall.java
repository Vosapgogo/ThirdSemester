package tutorials.threadControlAndAnimationInAWT;

import java.awt.*;

public abstract class ThreadBall extends Ball implements Runnable{
    public static final Object MONITOR = new Object();

    protected Thread thread;

    public ThreadBall(int x, int y) {
        super(x, y);
        thread = new Thread(this);
        thread.start();
    }

    @Override
    public void draw(Graphics g){
        g.setColor(Color.BLACK);
        super.draw(g);
    }

    @Override
    public void wakeUp() {
        synchronized (MONITOR) {
            MONITOR.notifyAll();
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                if (collidingX()) {
                    vx *= -1;
                    x += vx;
                    synchronized (MONITOR) {
                        MONITOR.wait();
                    }
                }
                if (collidingY()) {
                    vy *= -1;
                    y += vy;
                    synchronized (MONITOR) {
                        MONITOR.wait();
                    }
                }
                x += vx;
                y += vy;
                Thread.sleep(speed);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
