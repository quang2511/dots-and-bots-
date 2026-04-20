import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DotsAndBoxesAI {
    private GameEngine engine;
    private Random random = new Random();

    public DotsAndBoxesAI(GameEngine engine) {
        this.engine = engine;
    }

    public void makeAIMove() {
        if (engine.isGameOver()) return;

        Move completionMove = findCompletionMove();
        if (completionMove != null) {
            engine.makeMove(completionMove.r, completionMove.c, completionMove.isHorizontal);
            return;
        }

        List<Move> safeMoves = findSafeMoves();
        if (!safeMoves.isEmpty()) {
            Move move = safeMoves.get(random.nextInt(safeMoves.size()));
            engine.makeMove(move.r, move.c, move.isHorizontal);
        } else {
            List<Move> allValidMoves = findAllValidMoves();
            if (!allValidMoves.isEmpty()) {
                Move move = allValidMoves.get(random.nextInt(allValidMoves.size()));
                engine.makeMove(move.r, move.c, move.isHorizontal);
            }
        }
    }

    private Move findCompletionMove() {
        for (int i = 0; i < engine.getRows() - 1; i++) {
            for (int j = 0; j < engine.getCols() - 1; j++) {
                if (countFilledSides(i, j) == 3) return findEmptySide(i, j);
            }
        }
        return null;
    }

    private List<Move> findSafeMoves() {
        List<Move> allMoves = findAllValidMoves();
        List<Move> safeMoves = new ArrayList<>();
        for (Move move : allMoves) {
            if (isMoveSafe(move)) safeMoves.add(move);
        }
        return safeMoves;
    }

    private boolean isMoveSafe(Move move) {
        if (move.isHorizontal) {
            if (move.r > 0 && countFilledSides(move.r - 1, move.c) == 2) return false;
            if (move.r < engine.getRows() - 1 && countFilledSides(move.r, move.c) == 2) return false;
        } else {
            if (move.c > 0 && countFilledSides(move.r, move.c - 1) == 2) return false;
            if (move.c < engine.getCols() - 1 && countFilledSides(move.r, move.c) == 2) return false;
        }
        return true;
    }

    private List<Move> findAllValidMoves() {
        List<Move> moves = new ArrayList<>();
        for (int i = 0; i < engine.getRows(); i++) {
            for (int j = 0; j < engine.getCols() - 1; j++) {
                if (!engine.getHorizontalLines()[i][j]) moves.add(new Move(i, j, true));
            }
        }
        for (int i = 0; i < engine.getRows() - 1; i++) {
            for (int j = 0; j < engine.getCols(); j++) {
                if (!engine.getVerticalLines()[i][j]) moves.add(new Move(i, j, false));
            }
        }
        return moves;
    }

    private int countFilledSides(int r, int c) {
        int count = 0;
        if (engine.getHorizontalLines()[r][c]) count++;
        if (engine.getHorizontalLines()[r + 1][c]) count++;
        if (engine.getVerticalLines()[r][c]) count++;
        if (engine.getVerticalLines()[r][c + 1]) count++;
        return count;
    }

    private Move findEmptySide(int r, int c) {
        if (!engine.getHorizontalLines()[r][c]) return new Move(r, c, true);
        if (!engine.getHorizontalLines()[r + 1][c]) return new Move(r + 1, c, true);
        if (!engine.getVerticalLines()[r][c]) return new Move(r, c, false);
        if (!engine.getVerticalLines()[r][c + 1]) return new Move(r, c + 1, false);
        return null;
    }

    private static class Move {
        int r, c;
        boolean isHorizontal;
        Move(int r, int c, boolean isHorizontal) {
            this.r = r; this.c = c; this.isHorizontal = isHorizontal;
        }
    }
}