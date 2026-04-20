public class GameEngine {
    private int rows, cols;
    private boolean[][] horizontalLines;
    private boolean[][] verticalLines;
    private int[][] boxes; 
    private int player1Score = 0;
    private int player2Score = 0;
    private int currentPlayer = 1; 
    private boolean isGameOver = false;

  
    public GameEngine(int rows, int cols, int startingPlayer) {
        this.rows = rows;
        this.cols = cols;
        
        this.currentPlayer = startingPlayer; 
        
        horizontalLines = new boolean[rows][cols - 1];
        verticalLines = new boolean[rows - 1][cols];
        boxes = new int[rows - 1][cols - 1];
    }

    public boolean makeMove(int r, int c, boolean isHorizontal) {
        if (isHorizontal) {
            if (r < 0 || r >= rows || c < 0 || c >= cols - 1 || horizontalLines[r][c]) return false;
            horizontalLines[r][c] = true;
        } else {
            if (r < 0 || r >= rows - 1 || c < 0 || c >= cols || verticalLines[r][c]) return false;
            verticalLines[r][c] = true;
        }

        boolean boxesCompleted = checkAndFillBox(r, c, isHorizontal);
        if (!boxesCompleted) {
            currentPlayer = (currentPlayer == 1) ? 2 : 1;
        }
        checkGameOver();
        return true;
    }

    private boolean checkAndFillBox(int r, int c, boolean isHorizontal) {
        boolean completed = false;
        if (isHorizontal) {
            if (r > 0 && horizontalLines[r - 1][c] && verticalLines[r - 1][c] && verticalLines[r - 1][c + 1]) {
                boxes[r - 1][c] = currentPlayer;
                addScore();
                completed = true;
            }
            if (r < rows - 1 && horizontalLines[r + 1][c] && verticalLines[r][c] && verticalLines[r][c + 1]) {
                boxes[r][c] = currentPlayer;
                addScore();
                completed = true;
            }
        } else {
            if (c > 0 && verticalLines[r][c - 1] && horizontalLines[r][c - 1] && horizontalLines[r + 1][c - 1]) {
                boxes[r][c - 1] = currentPlayer;
                addScore();
                completed = true;
            }
            if (c < cols - 1 && verticalLines[r][c + 1] && horizontalLines[r][c] && horizontalLines[r + 1][c]) {
                boxes[r][c] = currentPlayer;
                addScore();
                completed = true;
            }
        }
        return completed;
    }

    private void addScore() {
        if (currentPlayer == 1) player1Score++;
        else player2Score++;
    }

    private void checkGameOver() {
        for (int i = 0; i < rows - 1; i++) {
            for (int j = 0; j < cols - 1; j++) {
                if (boxes[i][j] == 0) return;
            }
        }
        isGameOver = true;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public boolean[][] getHorizontalLines() { return horizontalLines; }
    public boolean[][] getVerticalLines() { return verticalLines; }
    public int[][] getBoxes() { return boxes; }
    public int getPlayer1Score() { return player1Score; }
    public int getPlayer2Score() { return player2Score; }
    public int getCurrentPlayer() { return currentPlayer; }
    public boolean isGameOver() { return isGameOver; }
}