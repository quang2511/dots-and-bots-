import javax.swing.*;
import java.awt.*;

public class MainMenuPanel extends JPanel {
    private DotsAndBoxes frame;

    public MainMenuPanel(DotsAndBoxes frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        
        
        setBackground(new Color(66, 133, 244)); 

        
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(80, 0, 50, 0));

        JLabel tabletopLabel = new JLabel("GAME");
        tabletopLabel.setFont(new Font("Arial", Font.BOLD, 40));
        tabletopLabel.setForeground(Color.WHITE);
        tabletopLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        JLabel dotsBoxesLabel = new JLabel("DOTS & BOXES");
        dotsBoxesLabel.setFont(new Font("Arial", Font.BOLD, 60)); 
        dotsBoxesLabel.setForeground(Color.WHITE);
        dotsBoxesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(tabletopLabel);
        titlePanel.add(Box.createRigidArea(new Dimension(0, 10))); 
        titlePanel.add(dotsBoxesLabel);

        add(titlePanel, BorderLayout.NORTH);

        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 0); 
        gbc.gridx = 0;

        
        JButton playButton = createStyledButton("Play");
        playButton.addActionListener(e -> frame.showCard("Options")); 
        gbc.gridy = 0;
        buttonPanel.add(playButton, gbc);

        
        JButton exitButton = createStyledButton("Exit");
        exitButton.addActionListener(e -> System.exit(0)); 
        gbc.gridy = 1;
        buttonPanel.add(exitButton, gbc);

        add(buttonPanel, BorderLayout.CENTER);
    }

    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        
        
        button.setForeground(Color.WHITE); 
        
        button.setFont(new Font("Arial", Font.BOLD, 36)); 
        button.setContentAreaFilled(false); 
        button.setFocusPainted(false); 
        
        
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        
        
        button.setPreferredSize(new Dimension(350, 80)); 
        
        button.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
        
        return button;
    }
}