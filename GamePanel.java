import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.sound.sampled.*;
import java.io.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Timer timer;
    private int pacX = 40, pacY = 40;
    private int dirX = 0, dirY = 0;
    private int ghostX = 200, ghostY = 200;
    private int score = 0;
    private Random rand = new Random();

    private final int TILE = 20;
    private final int[][] map = {
        {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
        {1,2,2,2,2,2,1,2,2,2,2,2,1,2,2,2,2,2,2,1},
        {1,2,1,1,1,2,1,2,1,1,1,2,1,2,1,1,1,1,2,1},
        {1,2,2,2,1,2,2,2,2,2,2,2,2,2,1,2,2,2,2,1},
        {1,2,1,2,1,2,1,1,1,2,1,1,1,2,1,2,1,1,2,1},
        {1,2,1,2,2,2,2,1,1,2,2,1,1,2,2,2,2,1,2,1},
        {1,2,1,1,1,1,2,2,2,2,2,2,2,2,1,1,1,1,2,1},
        {1,2,2,2,2,1,2,1,1,1,1,1,1,2,1,2,2,2,2,1},
        {1,2,1,1,2,1,2,2,2,2,2,2,2,2,1,2,1,1,2,1},
        {1,2,2,2,2,2,2,1,1,1,1,1,1,2,2,2,2,2,2,1},
        {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
    };

    public GamePanel() {
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(150, this);
    }

    public void startGame() {
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw map
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[0].length; col++) {
                if (map[row][col] == 1) {
                    g.setColor(Color.BLUE);
                    g.fillRect(col * TILE, row * TILE, TILE, TILE);
                } else if (map[row][col] == 2) {
                    g.setColor(Color.WHITE);
                    g.fillOval(col * TILE + 7, row * TILE + 7, 6, 6);
                }
            }
        }

        // Draw Pac-Man
        g.setColor(Color.YELLOW);
        g.fillArc(pacX, pacY, TILE, TILE, 30, 300);

        // Draw Ghost
        g.setColor(Color.RED);
        g.fillOval(ghostX, ghostY, TILE, TILE);

        // Score
        g.setColor(Color.GREEN);
        g.drawString("Score: " + score, 10, getHeight() - 10);
    }

    public void actionPerformed(ActionEvent e) {
        movePacman();
        moveGhost();
        eatPellet();
        checkProximity();
        repaint();
    }

    private void movePacman() {
        int nextX = pacX + dirX;
        int nextY = pacY + dirY;

        if (!isWall(nextX, nextY)) {
            pacX = nextX;
            pacY = nextY;
        }
    }

    private void moveGhost() {
        // Random ghost movement
        int[] dx = {0, 0, TILE, -TILE};
        int[] dy = {TILE, -TILE, 0, 0};
        int dir = rand.nextInt(4);
        int nextX = ghostX + dx[dir];
        int nextY = ghostY + dy[dir];

        if (!isWall(nextX, nextY)) {
            ghostX = nextX;
            ghostY = nextY;
        }
    }

    private boolean isWall(int x, int y) {
        int col = x / TILE;
        int row = y / TILE;
        if (col < 0 || row < 0 || row >= map.length || col >= map[0].length) return true;
        return map[row][col] == 1;
    }

    private void eatPellet() {
        int col = pacX / TILE;
        int row = pacY / TILE;
        if (map[row][col] == 2) {
            map[row][col] = 0;
            score += 10;
        }
    }

    private void checkProximity() {
        int distX = Math.abs(pacX - ghostX);
        int distY = Math.abs(pacY - ghostY);
        if (distX < 40 && distY < 40) {
            playAlertSound();
        }
    }

    private void playAlertSound() {
        try {
            File soundFile = new File("alert.wav");
            AudioInputStream audio = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } catch (Exception ex) {
            System.out.println("Sound error: " + ex.getMessage());
        }
    }

    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> { dirX = -TILE; dirY = 0; }
            case KeyEvent.VK_RIGHT -> { dirX = TILE; dirY = 0; }
            case KeyEvent.VK_UP -> { dirY = -TILE; dirX = 0; }
            case KeyEvent.VK_DOWN -> { dirY = TILE; dirX = 0; }
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}
}
