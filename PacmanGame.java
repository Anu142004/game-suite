import javax.swing.JFrame;

public class PacmanGame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Pac-Man Game");
        GamePanel gamePanel = new GamePanel();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 460);
        frame.add(gamePanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        gamePanel.startGame();
    }
}
