import javax.swing.*;
import java.awt.*;

public class DotsAndBoxes extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public DotsAndBoxes() {
        setTitle("Dots and Boxes");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(new MainMenuPanel(this), "MainMenu");
        mainPanel.add(new OptionsPanel(this), "Options");

        add(mainPanel);
        cardLayout.show(mainPanel, "MainMenu");
    }

    public void showCard(String cardName) {
        cardLayout.show(mainPanel, cardName);
    }

   
    public void startGame(int players, int rows, int cols, int startingPlayer) {
        GamePanel gamePanel = new GamePanel(this, players, rows, cols, startingPlayer);
        
        Component[] comps = mainPanel.getComponents();
        for (Component c : comps) {
            if (c instanceof GamePanel) {
                mainPanel.remove(c);
            }
        }
        
        mainPanel.add(gamePanel, "Game");
        showCard("Game");
        
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void showGameOver(int p1Score, int p2Score) {
        GameOverPanel gameOverPanel = new GameOverPanel(this, p1Score, p2Score);
        Component[] comps = mainPanel.getComponents();
        for (Component c : comps) {
            if (c instanceof GameOverPanel) mainPanel.remove(c);
        }
        mainPanel.add(gameOverPanel, "GameOver");
        showCard("GameOver");
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DotsAndBoxes().setVisible(true);
        });
    }
}