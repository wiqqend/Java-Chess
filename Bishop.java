import java.util.ArrayList;
import java.util.List;
/**
 * Bishop: move diagonally
 */
public class Bishop extends Piece {
    public Bishop(char color) {
        super(color);
    }
    @Override 
    public char getType() {
        return 'B';
    }
    @Override 
    public List<int[]> getMoves(Board board, int row, int col) {
        List<int[]> moves = new ArrayList<>();
        addMoves(board, row, col, DIAG, true, moves);
        return moves;
    }
}