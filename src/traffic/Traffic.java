
package traffic;
import javax.swing.*;
import java.awt.*;

public class Traffic extends JPanel {

    String light = "red";
    int seconds = 0;
    Timer timer;

    Traffic() {
        timer = new Timer(1000, e -> {
            seconds++;

            if (light.equals("red") && seconds == 10) {
                light = "yellow";
                seconds = 0;
            } else if (light.equals("yellow") && seconds == 3) {
                light = "green";
                seconds = 0;
            } else if (light.equals("green") && seconds == 7) {
                light = "red";
                seconds = 0;
            }

            repaint();   
        });
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(110, 30, 80, 240);

        if (light.equals("red")) {
            g.setColor(Color.RED);
        } else {
            g.setColor(Color.RED.darker().darker());
        }
        g.fillOval(120, 45, 60, 60);

        if (light.equals("yellow")) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(Color.YELLOW.darker().darker());
        }
        g.fillOval(120, 120, 60, 60);

        if (light.equals("green")) {
            g.setColor(Color.GREEN);
        } else {
            g.setColor(Color.GREEN.darker().darker());
        }
        g.fillOval(120, 195, 60, 60);

       
        int limit;
        if (light.equals("red")) {
            limit = 10;
        } else if (light.equals("yellow")) {
            limit = 3;
        } else {
            limit = 7;
        }
        int left = limit - seconds;

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString(left + "", 135, 310);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("traffic light");
        Traffic p = new Traffic();
        JButton restart = new JButton("Restart");

        restart.addActionListener(e -> {
            p.light = "red";
            p.seconds = 0;
            p.timer.restart();
            p.repaint();
        });

        f.add(p, BorderLayout.CENTER);
        f.add(restart, BorderLayout.SOUTH);

        f.setBounds(60, 60, 320, 380);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}