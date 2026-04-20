import javax.swing.*;
import java.awt.*;

public class GameOverPanel extends JPanel {
    public GameOverPanel(DotsAndBoxes frame, int p1Score, int p2Score) {
        setLayout(new GridBagLayout());
        setBackground(new Color(30, 144, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0;

        String winnerStr;
        if (p1Score > p2Score) winnerStr = "PLAYER 1 WINS!";
        else if (p2Score > p1Score) winnerStr = "PLAYER 2 WINS!";
        else winnerStr = "IT'S A DRAW!";

        JLabel resultLabel = new JLabel(winnerStr);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 40));
        resultLabel.setForeground(Color.WHITE);
        add(resultLabel, gbc);

        gbc.gridy++;
        JLabel scoreLabel = new JLabel("P1: " + p1Score + " - P2: " + p2Score);
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        scoreLabel.setForeground(Color.WHITE);
        add(scoreLabel, gbc);

        gbc.gridy++;
        JButton playAgainBtn = new JButton("Play Again");
        playAgainBtn.addActionListener(e -> frame.showCard("Options"));
        add(playAgainBtn, gbc);

        gbc.gridy++;
        JButton menuBtn = new JButton("Main Menu");
        menuBtn.addActionListener(e -> frame.showCard("MainMenu"));
        add(menuBtn, gbc);
    }
}