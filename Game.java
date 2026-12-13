// Game.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Game extends JFrame {
    private int score = 0;
    private JLabel label;

    public Game() {
        super("Click the Button Game");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        label = new JLabel("Score: 0");
        JButton button = new JButton("Click Me!");

        button.addActionListener(e -> {
            score++;
            label.setText("Score: " + score);
        });

        add(label);
        add(button);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Game();
    }
}
