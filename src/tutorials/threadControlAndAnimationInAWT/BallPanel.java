package tutorials.threadControlAndAnimationInAWT;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class BallPanel extends Panel implements Runnable, ActionListener {
    private List<Ball> ballList;

    public BallPanel() {
        ballList = new ArrayList<>();
        new Thread(this).start();
    }

    public void paint(Graphics g) {
        for (Ball b : ballList) {
            b.draw(g);
        }
    }

    public void shake() {
        for (Ball b : ballList) {
            b.wakeUp();
        }
    }

    @Override
    public void run() {
        while(true) {
            repaint();
            try {
                Thread.sleep(33);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Ball ball = new ThreadBall(getWidth() / 2, getHeight() / 2) {
            @Override
            public boolean collidingX() {
                int nx = x + vx;
                return nx - 3 < 0 || nx + 3 > BallPanel.this.getWidth();
            }

            @Override
            public boolean collidingY() {
                int ny = y + vy;
                return ny - 3 < 0 || ny + 3 > BallPanel.this.getHeight();
            }
        };
        ballList.add(ball);

        Ball scheduledBall = new ScheduleBall(getWidth() / 2, getHeight() / 2) {
            @Override
            public boolean collidingX() {
                int nx = x + vx;
                return nx - 5 < 0 || nx + 5 > BallPanel.this.getWidth();
            }

            @Override
            public boolean collidingY() {
                int ny = y + vy;
                return ny - 5 < 0 || ny + 5 > BallPanel.this.getHeight();
            }
        };
        ballList.add(scheduledBall);

        Ball vTheaddBall = new VThreadBall(getWidth() / 2, getHeight() / 2) {
            @Override
            public boolean collidingX() {
                int nx = x + vx;
                return nx - 5 < 0 || nx + 5 > BallPanel.this.getWidth();
            }

            @Override
            public boolean collidingY() {
                int ny = y + vy;
                return ny - 5 < 0 || ny + 5 > BallPanel.this.getHeight();
            }
        };
        ballList.add(vTheaddBall);

        Ball vsThreadBall = new VsThreadBall(getWidth() / 2, getHeight() / 2) {
            @Override
            public boolean collidingX() {
                int nx = x + vx;
                return nx - 5 < 0 || nx + 5 > BallPanel.this.getWidth();
            }

            @Override
            public boolean collidingY() {
                int ny = y + vy;
                return ny - 5 < 0 || ny + 5 > BallPanel.this.getHeight();
            }
        };
        ballList.add(vsThreadBall);
    }

}
