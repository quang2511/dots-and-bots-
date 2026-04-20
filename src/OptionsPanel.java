import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

public class OptionsPanel extends JPanel {
    private DotsAndBoxes frame;
    private int players = 1;
    private int rows = 4;
    private int cols = 6;
    private int startingPlayer = 1; 

    private JLabel playersLabel;
    private JLabel sizeLabel;
    
    
    private JButton p1IconBtn;
    private JButton p2IconBtn;

    public OptionsPanel(DotsAndBoxes frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBackground(new Color(66, 133, 244)); 

       
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);
        JButton backBtn = createFlickButton("< Quay lại", 16, 120, 40);
        backBtn.addActionListener(e -> frame.showCard("MainMenu"));
        topPanel.add(backBtn);
        add(topPanel, BorderLayout.NORTH);

        
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.insets = new Insets(5, 10, 5, 10); 
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;

        JLabel titleLabel = new JLabel("OPTIONS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 42)); 
        titleLabel.setForeground(Color.WHITE);
        centerPanel.add(titleLabel, gbc);

        
        gbc.gridy++;
        JLabel chooseLabel = new JLabel("Choose Players");
        chooseLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        chooseLabel.setForeground(Color.WHITE);
        centerPanel.add(chooseLabel, gbc);

        gbc.gridy++; gbc.gridwidth = 1;
        JButton prevPlayerBtn = createFlickButton("<", 20, 50, 40);
        playersLabel = new JLabel(players + " players", SwingConstants.CENTER);
        playersLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        playersLabel.setForeground(Color.WHITE);
        playersLabel.setPreferredSize(new Dimension(140, 40));
        playersLabel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2)); 
        JButton nextPlayerBtn = createFlickButton(">", 20, 50, 40);

        prevPlayerBtn.addActionListener(e -> updatePlayers(-1));
        nextPlayerBtn.addActionListener(e -> updatePlayers(1));

        centerPanel.add(prevPlayerBtn, gbc);
        gbc.gridx = 1; centerPanel.add(playersLabel, gbc);
        gbc.gridx = 2; centerPanel.add(nextPlayerBtn, gbc);

        
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 3;
        gbc.insets = new Insets(15, 10, 15, 10); 
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 5));
        iconPanel.setOpaque(false);
        
        iconPanel.setMinimumSize(new Dimension(300, 100));
        iconPanel.setPreferredSize(new Dimension(300, 100));

        
        p1IconBtn = createPlayerIconButton("P1", new Color(220, 60, 60));
        loadIconSafe(p1IconBtn, "user.png");
        p1IconBtn.addActionListener(e -> {
            startingPlayer = 1;
            updateHighlight();
        });

        
        p2IconBtn = createPlayerIconButton("AI", new Color(46, 204, 113));
        loadIconSafe(p2IconBtn, "computer.png");
        p2IconBtn.addActionListener(e -> {
            startingPlayer = 2;
            updateHighlight();
        });

        iconPanel.add(p1IconBtn);
        iconPanel.add(p2IconBtn);
        centerPanel.add(iconPanel, gbc);
        
        updateHighlight();

       
        gbc.insets = new Insets(5, 10, 5, 10); 
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 3;
        JLabel boardSizeText = new JLabel("Board Size");
        boardSizeText.setFont(new Font("Arial", Font.PLAIN, 24));
        boardSizeText.setForeground(Color.WHITE);
        centerPanel.add(boardSizeText, gbc);

        gbc.gridy++; gbc.gridwidth = 1;
        JButton prevSizeBtn = createFlickButton("<", 20, 50, 40);
        sizeLabel = new JLabel(rows + " x " + cols, SwingConstants.CENTER);
        sizeLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        sizeLabel.setForeground(Color.WHITE);
        sizeLabel.setPreferredSize(new Dimension(140, 40));
        sizeLabel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2)); 
        JButton nextSizeBtn = createFlickButton(">", 20, 50, 40);

        prevSizeBtn.addActionListener(e -> updateSize(-1));
        nextSizeBtn.addActionListener(e -> updateSize(1));

        centerPanel.add(prevSizeBtn, gbc);
        gbc.gridx = 1; centerPanel.add(sizeLabel, gbc);
        gbc.gridx = 2; centerPanel.add(nextSizeBtn, gbc);

        // --- NÚT START ---
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 3;
        gbc.insets = new Insets(25, 10, 10, 10);
        JButton startBtn = createFlickButton("Start", 32, 180, 55);
        
        startBtn.addActionListener(e -> frame.startGame(players, rows, cols, startingPlayer));
        centerPanel.add(startBtn, gbc);

        add(centerPanel, BorderLayout.CENTER);
    }

    private void updatePlayers(int delta) {
        players += delta;
        if (players < 1) players = 1;
        if (players > 2) players = 2;
        playersLabel.setText(players + " players");
        
        
        if (players == 1) {
            p2IconBtn.setText("AI");
            p2IconBtn.setBackground(new Color(46, 204, 113)); 
            
        } else {
            p2IconBtn.setText("P2");
            p2IconBtn.setBackground(new Color(243, 156, 18)); 
            
        }
    }

    private void updateSize(int delta) {
        if (delta > 0) { rows += 2; cols += 2; } 
        else { rows -= 2; cols -= 2; }
        if (rows < 4) { rows = 4; cols = 6; }
        if (rows > 12) { rows = 12; cols = 16; } 
        sizeLabel.setText(rows + " x " + cols);
    }

    
    private void updateHighlight() {
        if (startingPlayer == 1) {
            p1IconBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 4));
            p2IconBtn.setBorder(BorderFactory.createLineBorder(p2IconBtn.getBackground(), 4));
        } else {
            p1IconBtn.setBorder(BorderFactory.createLineBorder(p1IconBtn.getBackground(), 4));
            p2IconBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 4));
        }
    }

    
    private JButton createPlayerIconButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setVerticalTextPosition(SwingConstants.BOTTOM);
        btn.setHorizontalTextPosition(SwingConstants.CENTER);
        btn.setPreferredSize(new Dimension(80, 80));
        btn.setMinimumSize(new Dimension(80, 80));
        btn.setMaximumSize(new Dimension(80, 80));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    
    private void loadIconSafe(JButton btn, String filename) {
        try {
            Image img = null;
            File f1 = new File("src/" + filename);
            File f2 = new File(filename);
            java.net.URL url = getClass().getResource("/" + filename);

            if (url != null) {
                img = new ImageIcon(url).getImage();
            } else if (f1.exists()) {
                img = new ImageIcon(f1.getAbsolutePath()).getImage();
            } else if (f2.exists()) {
                img = new ImageIcon(f2.getAbsolutePath()).getImage();
            }

            if (img != null) {
                Image scaled = img.getScaledInstance(35, 35, Image.SCALE_SMOOTH);
                btn.setIcon(new ImageIcon(scaled));
            }
        } catch (Exception e) {
            System.out.println("Lỗi tải icon: " + filename);
        }
    }

    private JButton createFlickButton(String text, int fontSize, int width, int height) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, fontSize));
        button.setForeground(Color.BLACK); 
        button.setBackground(Color.WHITE); 
        button.setOpaque(true);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        button.setPreferredSize(new Dimension(width, height));
        button.setMinimumSize(new Dimension(width, height));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(220, 255, 255)); 
                button.setBorder(BorderFactory.createLineBorder(new Color(0, 255, 255), 2));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(Color.WHITE);
                button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            }
        });
        return button;
    }
}