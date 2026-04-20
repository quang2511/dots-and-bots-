import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameBoardPanel extends JPanel {
    private GameEngine engine;
    private DotsAndBoxesAI ai;
    private GamePanel parent; 
    private int dotSize = 12;
    private int spacing = 50; 
    private int offsetX, offsetY;
    private boolean isSinglePlayer;
    
    private int selectedRow = -1;
    private int selectedCol = -1;

    public GameBoardPanel(GameEngine engine, boolean isSinglePlayer, GamePanel parent) {
        this.engine = engine;
        this.isSinglePlayer = isSinglePlayer;
        this.parent = parent;
        if (isSinglePlayer) this.ai = new DotsAndBoxesAI(engine);
        setBackground(new Color(210, 240, 255)); 

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (engine.isGameOver() || (isSinglePlayer && engine.getCurrentPlayer() == 2)) return;
                handleMouseClick(e.getX(), e.getY());
            }
        });
    }

    public void startAITurnIfNeeded() {
        if (isSinglePlayer && engine.getCurrentPlayer() == 2 && !engine.isGameOver()) {
            executeAITurn();
        }
    }

    private void handleMouseClick(int x, int y) {
        int clickRadius = spacing / 2; // Bán kính click tự động co giãn theo ô
        if (clickRadius > 20) clickRadius = 20;

        int clickedRow = -1;
        int clickedCol = -1;

        for (int i = 0; i < engine.getRows(); i++) {
            for (int j = 0; j < engine.getCols(); j++) {
                int dotX = offsetX + j * spacing;
                int dotY = offsetY + i * spacing;
                if (Math.hypot(x - dotX, y - dotY) <= clickRadius) {
                    clickedRow = i;
                    clickedCol = j;
                    break;
                }
            }
            if (clickedRow != -1) break;
        }

        if (clickedRow == -1) return;

        if (selectedRow == -1) {
            selectedRow = clickedRow;
            selectedCol = clickedCol;
            repaint(); 
        } else {
            boolean isAdjacent = false;
            boolean isHorizontal = false;
            int moveR = -1, moveC = -1;

            if (clickedRow == selectedRow && Math.abs(clickedCol - selectedCol) == 1) {
                isAdjacent = true;
                isHorizontal = true;
                moveR = clickedRow;
                moveC = Math.min(clickedCol, selectedCol);
            } else if (clickedCol == selectedCol && Math.abs(clickedRow - selectedRow) == 1) {
                isAdjacent = true;
                isHorizontal = false;
                moveR = Math.min(clickedRow, selectedRow);
                moveC = clickedCol;
            }

            if (isAdjacent) {
                boolean validMove = engine.makeMove(moveR, moveC, isHorizontal);
                selectedRow = -1; 
                selectedCol = -1;

                if (validMove) {
                    repaint();
                    parent.updateUIState();
                    if (engine.isGameOver()) {
                        parent.gameOver();
                    } else if (isSinglePlayer && engine.getCurrentPlayer() == 2) {
                        executeAITurn(); 
                    }
                }
            } else if (clickedRow == selectedRow && clickedCol == selectedCol) {
                selectedRow = -1;
                selectedCol = -1;
                repaint();
            } else {
                selectedRow = clickedRow;
                selectedCol = clickedCol;
                repaint();
            }
        }
    }

    private void executeAITurn() {
        Timer timer = new Timer(600, e -> {
            if (engine.isGameOver()) return;
            
            ai.makeAIMove();
            
            repaint();
            parent.updateUIState();
            
            if (engine.isGameOver()) {
                parent.gameOver();
            } else if (engine.getCurrentPlayer() == 2) {
                executeAITurn();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

      
        int padding = 120; 
        int availableWidth = getWidth() - padding;
        int availableHeight = getHeight() - padding;

        
        int spaceX = availableWidth / Math.max(1, engine.getCols() - 1);
        int spaceY = availableHeight / Math.max(1, engine.getRows() - 1);

       
        spacing = Math.min(spaceX, spaceY);
        
        
        if (spacing > 60) spacing = 60; 
        if (spacing < 20) spacing = 20;

        int boardWidth = (engine.getCols() - 1) * spacing;
        int boardHeight = (engine.getRows() - 1) * spacing;
        offsetX = (getWidth() - boardWidth) / 2;
        offsetY = (getHeight() - boardHeight) / 2;
        

        int[][] boxes = engine.getBoxes();
        for (int i = 0; i < engine.getRows() - 1; i++) {
            for (int j = 0; j < engine.getCols() - 1; j++) {
                if (boxes[i][j] == 1) {
                    g2d.setColor(new Color(135, 206, 250)); 
                    g2d.fillRect(offsetX + j * spacing, offsetY + i * spacing, spacing, spacing);
                } else if (boxes[i][j] == 2) {
                    g2d.setColor(new Color(255, 182, 193)); 
                    g2d.fillRect(offsetX + j * spacing, offsetY + i * spacing, spacing, spacing);
                }
            }
        }

        g2d.setStroke(new BasicStroke(4));
        g2d.setColor(Color.BLACK);
        boolean[][] hLines = engine.getHorizontalLines();
        for (int i = 0; i < engine.getRows(); i++) {
            for (int j = 0; j < engine.getCols() - 1; j++) {
                if (hLines[i][j]) g2d.drawLine(offsetX + j * spacing, offsetY + i * spacing, offsetX + (j + 1) * spacing, offsetY + i * spacing);
            }
        }

        boolean[][] vLines = engine.getVerticalLines();
        for (int i = 0; i < engine.getRows() - 1; i++) {
            for (int j = 0; j < engine.getCols(); j++) {
                if (vLines[i][j]) g2d.drawLine(offsetX + j * spacing, offsetY + i * spacing, offsetX + j * spacing, offsetY + (i + 1) * spacing);
            }
        }

        for (int i = 0; i < engine.getRows(); i++) {
            for (int j = 0; j < engine.getCols(); j++) {
                int cx = offsetX + j * spacing;
                int cy = offsetY + i * spacing;
                
                if (i == selectedRow && j == selectedCol) {
                    g2d.setColor(Color.RED);
                    g2d.fillOval(cx - (dotSize + 8) / 2, cy - (dotSize + 8) / 2, dotSize + 8, dotSize + 8);
                } else {
                    g2d.setColor(Color.DARK_GRAY);
                    g2d.fillOval(cx - dotSize / 2, cy - dotSize / 2, dotSize, dotSize);
                }
            }
        }
    }
}