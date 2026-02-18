import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class Stopwatch implements Runnable {
    private JLabel timeLabel;
    private boolean running;
    private int seconds;

    public Stopwatch(JLabel label) {
        this.timeLabel = label;
    }

    public void run() {
        while (true) {
            if (running) {
                seconds++;
                timeLabel.setText("Time: " + seconds + " sec");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    public void start() {
        running = true;
    }

    public void stop() {
        running = false;
    }

    public void reset() {
        running = false;
        seconds = 0;
        timeLabel.setText("Time: 0 sec");
    }
}

public class ques2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Stopwatch");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel timeLabel = new JLabel("Time: 0 sec", SwingConstants.CENTER);
        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton resetButton = new JButton("Reset");

        Stopwatch stopwatch = new Stopwatch(timeLabel);
        Thread thread = new Thread(stopwatch);
        thread.start();

        startButton.addActionListener(e -> stopwatch.start());
        stopButton.addActionListener(e -> stopwatch.stop());
        resetButton.addActionListener(e -> stopwatch.reset());

        JPanel panel = new JPanel();
        panel.add(startButton);
        panel.add(stopButton);
        panel.add(resetButton);

        frame.setLayout(new BorderLayout());
        frame.add(timeLabel, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
