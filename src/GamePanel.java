import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage; 
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;

public class GamePanel extends JPanel {
    private DotsAndBoxes frame;
    private GameEngine engine;
    private boolean isSinglePlayer;
    private int startingPlayer; 
    
    private JPanel sideMenuPanel;
    private JPanel settingsMenuPanel;
    private JLabel turnIconLabel;
    private JLabel turnTextLabel;
    private JLabel p1ScoreLabel;
    private JLabel p2ScoreLabel;
    
    private boolean isSoundOn = true;
    private Clip bgmClip; 
    
    private final int TOP_ICON_SIZE = 40;
    private final int PLAYER_ICON_SIZE = 50;

    public GamePanel(DotsAndBoxes frame, int players, int rows, int cols, int startingPlayer) {
        this.frame = frame;
        this.startingPlayer = startingPlayer;
        this.engine = new GameEngine(rows, cols, startingPlayer); 
        this.isSinglePlayer = (players == 1);
        
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255)); 

        if (isSoundOn) {
            playMusic("nhacnen.wav");
        }

        sideMenuPanel = new JPanel();
        sideMenuPanel.setLayout(new BorderLayout());
        sideMenuPanel.setPreferredSize(new Dimension(280, 0));
        sideMenuPanel.setBackground(new Color(102, 192, 192)); 
        sideMenuPanel.setVisible(false);

        JPanel menuHeader = new JPanel(new BorderLayout());
        menuHeader.setBackground(new Color(160, 190, 240)); 
        menuHeader.setPreferredSize(new Dimension(280, 60));

        JButton closeMenuBtn = new JButton("\u2716"); 
        closeMenuBtn.setFont(new Font("Arial", Font.BOLD, 22));
        closeMenuBtn.setFocusPainted(false);
        closeMenuBtn.setContentAreaFilled(false);
        closeMenuBtn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        closeMenuBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeMenuBtn.addActionListener(e -> {
            sideMenuPanel.setVisible(false);
            revalidate(); repaint();
        });
        menuHeader.add(closeMenuBtn, BorderLayout.WEST);

        JLabel menuTitleLabel = new JLabel("MENU", SwingConstants.CENTER);
        menuTitleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        menuTitleLabel.setForeground(Color.BLACK);
        menuTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 40)); 
        menuHeader.add(menuTitleLabel, BorderLayout.CENTER);

        sideMenuPanel.add(menuHeader, BorderLayout.NORTH);

        JPanel menuOptions = new JPanel();
        menuOptions.setLayout(new BoxLayout(menuOptions, BoxLayout.Y_AXIS));
        menuOptions.setOpaque(false);

        JButton restartBtn = createMenuListItem("START GAME OVER");
        restartBtn.addActionListener(e -> {
            stopMusic(); 
            int p = isSinglePlayer ? 1 : 2;
            frame.startGame(p, engine.getRows(), engine.getCols(), this.startingPlayer); 
        });

        JButton exitBtn = createMenuListItem("EXIT TO MAIN MENU");
        exitBtn.addActionListener(e -> {
            stopMusic(); 
            frame.showCard("MainMenu");
        });

        menuOptions.add(restartBtn);
        menuOptions.add(exitBtn);
        sideMenuPanel.add(menuOptions, BorderLayout.CENTER);

        add(sideMenuPanel, BorderLayout.WEST);

        
        settingsMenuPanel = new JPanel();
        settingsMenuPanel.setLayout(new BorderLayout());
        settingsMenuPanel.setPreferredSize(new Dimension(280, 0));
        settingsMenuPanel.setBackground(new Color(102, 192, 192)); 
        settingsMenuPanel.setVisible(false); 

        JPanel settingsHeader = new JPanel(new BorderLayout());
        settingsHeader.setBackground(new Color(160, 190, 240)); 
        settingsHeader.setPreferredSize(new Dimension(280, 60));

        JLabel settingsTitleLabel = new JLabel("SETTING", SwingConstants.CENTER);
        settingsTitleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        settingsTitleLabel.setForeground(Color.BLACK);
        settingsTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0)); 
        settingsHeader.add(settingsTitleLabel, BorderLayout.CENTER);

        JButton closeSettingsBtn = new JButton("\u2716"); 
        closeSettingsBtn.setFont(new Font("Arial", Font.BOLD, 22));
        closeSettingsBtn.setFocusPainted(false);
        closeSettingsBtn.setContentAreaFilled(false);
        closeSettingsBtn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        closeSettingsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeSettingsBtn.addActionListener(e -> {
            settingsMenuPanel.setVisible(false);
            revalidate(); repaint();
        });
        settingsHeader.add(closeSettingsBtn, BorderLayout.EAST);

        settingsMenuPanel.add(settingsHeader, BorderLayout.NORTH);

        JPanel settingsOptions = new JPanel();
        settingsOptions.setLayout(new BoxLayout(settingsOptions, BoxLayout.Y_AXIS));
        settingsOptions.setOpaque(false);

        JPanel soundPanel = new JPanel(new BorderLayout());
        soundPanel.setOpaque(false);
        soundPanel.setAlignmentX(Component.LEFT_ALIGNMENT); 
        soundPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        soundPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, Color.BLACK),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel soundLabel = new JLabel("SOUND EFFECTS");
        soundLabel.setFont(new Font("Arial", Font.BOLD, 18));
        soundLabel.setForeground(Color.BLACK);
        soundPanel.add(soundLabel, BorderLayout.WEST);

        JButton soundToggleBtn = new JButton(isSoundOn ? "on  \u25CF" : "\u25CF  off") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isSoundOn) g2.setColor(new Color(153, 255, 51)); 
                else g2.setColor(Color.LIGHT_GRAY); 
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
            }
        };
        soundToggleBtn.setOpaque(false);
        soundToggleBtn.setContentAreaFilled(false);
        soundToggleBtn.setBorderPainted(false);
        soundToggleBtn.setForeground(Color.WHITE);
        soundToggleBtn.setFont(new Font("Arial", Font.BOLD, 16));
        soundToggleBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        soundToggleBtn.setPreferredSize(new Dimension(80, 35));
        
        soundToggleBtn.addActionListener(e -> {
            isSoundOn = !isSoundOn;
            if (isSoundOn) {
                soundToggleBtn.setText("on  \u25CF");
                if (bgmClip != null && !bgmClip.isRunning()) {
                    bgmClip.start();
                    bgmClip.loop(Clip.LOOP_CONTINUOUSLY);
                } else {
                    playMusic("nhacnen.wav");
                }
            } else {
                soundToggleBtn.setText("\u25CF  off");
                stopMusic();
            }
            soundToggleBtn.repaint();
        });
        
        JPanel toggleWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        toggleWrapper.setOpaque(false);
        toggleWrapper.add(soundToggleBtn);
        soundPanel.add(toggleWrapper, BorderLayout.EAST);
        
        settingsOptions.add(soundPanel);

        JButton returnBtn = createMenuListItem("RETURN");
        returnBtn.addActionListener(e -> {
            stopMusic(); 
            frame.showCard("Options");
        });
        settingsOptions.add(returnBtn);

        settingsMenuPanel.add(settingsOptions, BorderLayout.CENTER);
        add(settingsMenuPanel, BorderLayout.EAST);

      
        JPanel mainView = new JPanel(new BorderLayout());
        mainView.setOpaque(false);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false); 
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton menuBtn = createIconButton("menu.png", TOP_ICON_SIZE);
        menuBtn.addActionListener(e -> {
            settingsMenuPanel.setVisible(false); 
            sideMenuPanel.setVisible(true);
            revalidate(); repaint();
        });
        topPanel.add(menuBtn, BorderLayout.WEST);

        JPanel turnIndicatorPanel = new JPanel();
        turnIndicatorPanel.setOpaque(false);
        turnIconLabel = new JLabel(); 
        turnTextLabel = new JLabel(); 
        turnTextLabel.setFont(new Font("Arial", Font.BOLD, 20));
        turnIndicatorPanel.add(turnIconLabel);
        turnIndicatorPanel.add(turnTextLabel);
        topPanel.add(turnIndicatorPanel, BorderLayout.CENTER);

        JButton settingsBtn = createIconButton("gear.png", TOP_ICON_SIZE);
        settingsBtn.addActionListener(e -> {
            sideMenuPanel.setVisible(false); 
            settingsMenuPanel.setVisible(true);
            revalidate(); repaint();
        });
        topPanel.add(settingsBtn, BorderLayout.EAST);

        mainView.add(topPanel, BorderLayout.NORTH);

        GameBoardPanel boardPanel = new GameBoardPanel(engine, isSinglePlayer, this);
        mainView.add(boardPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 20, 0)); 
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JPanel p1Area = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p1Area.setOpaque(false);
       
        p1ScoreLabel = new JLabel("P1: 0");
        p1ScoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        p1Area.add(p1ScoreLabel);
        bottomPanel.add(p1Area);
        
        JPanel p2Area = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        p2Area.setOpaque(false);
        String p2Name = isSinglePlayer ? "AI" : "P2";

        p2ScoreLabel = new JLabel(p2Name + ": 0");
        p2ScoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
        p2Area.add(p2ScoreLabel);
        bottomPanel.add(p2Area);

        mainView.add(bottomPanel, BorderLayout.SOUTH);

        add(mainView, BorderLayout.CENTER);
        updateUIState();
        
        boardPanel.startAITurnIfNeeded();
    }

    private void playMusic(String filename) {
        try {
            AudioInputStream audioInput = null;
            java.net.URL soundURL = getClass().getResource("/" + filename);
            if (soundURL != null) {
                audioInput = AudioSystem.getAudioInputStream(soundURL);
            } else {
                File f1 = new File("src/" + filename);
                File f2 = new File(filename);
                if (f1.exists()) audioInput = AudioSystem.getAudioInputStream(f1);
                else if (f2.exists()) audioInput = AudioSystem.getAudioInputStream(f2);
            }

            if (audioInput != null) {
                bgmClip = AudioSystem.getClip();
                bgmClip.open(audioInput);
                bgmClip.loop(Clip.LOOP_CONTINUOUSLY); 
                bgmClip.start();
            } else {
                System.out.println("❌ VẪN KHÔNG THẤY NHẠC NỀN: " + filename);
            }
        } catch (Exception ex) {
            System.out.println("❌ LỖI ĐỊNH DẠNG FILE (.wav): " + ex.getMessage());
        }
    }

    private void stopMusic() {
        if (bgmClip != null && bgmClip.isRunning()) {
            bgmClip.stop();
        }
    }

    public void updateUIState() {
        int currentPlayer = engine.getCurrentPlayer();
        String iconPath = (currentPlayer == 1) ? "user.png" : "computer.png";
        String turnText = (currentPlayer == 1) ? "P1 Turn" : (isSinglePlayer ? "AI Turn" : "P2 Turn");

        turnIconLabel.setIcon(new ImageIcon(getScaledImage(iconPath, PLAYER_ICON_SIZE, PLAYER_ICON_SIZE)));
        turnTextLabel.setText(turnText);
        p1ScoreLabel.setText("P1: " + engine.getPlayer1Score());
        p2ScoreLabel.setText((isSinglePlayer ? "AI: " : "P2: ") + engine.getPlayer2Score());
    }

    public void gameOver() {
        stopMusic();
        frame.showGameOver(engine.getPlayer1Score(), engine.getPlayer2Score());
    }

    private JButton createMenuListItem(String text) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true); 
        button.setBackground(new Color(102, 192, 192)); 
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, Color.BLACK),
                BorderFactory.createEmptyBorder(20, 15, 20, 15)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(140, 220, 220)); 
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(102, 192, 192));
            }
        });
        return button;
    }

    private JButton createIconButton(String iconPath, int size) {
        JButton button = new JButton(new ImageIcon(getScaledImage(iconPath, size, size))) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(Color.WHITE);
                g.fillOval(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(size + 10, size + 10)); 
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

   
    private Image getScaledImage(String filename, int w, int h) {
        try {
            Image img = null;
            java.net.URL url = getClass().getResource("/" + filename);
            if (url != null) {
                img = new ImageIcon(url).getImage();
            } else {
                File f1 = new File("src/" + filename);
                File f2 = new File(filename);
                if (f1.exists()) img = new ImageIcon(f1.getAbsolutePath()).getImage();
                else if (f2.exists()) img = new ImageIcon(f2.getAbsolutePath()).getImage();
            }
            
            if (img != null) {
                return img.getScaledInstance(w, h, Image.SCALE_SMOOTH);
            } else {
                
                return new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            }
        } catch (Exception e) {
            System.out.println("Lỗi tải icon: " + filename);
            return new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        }
    }
}