import java.util.ArrayList;
import java.util.List;
public class King extends Piece{
    public King(char color) { 
        super(color); 
    }
    @Override 
    public char getType() {
        return 'K';
    }

    @Override
    public List<int[]> getMoves(Board board, int row, int col) {
        List<int[]> moves = new ArrayList<>();
        addMoves(board, row, col, NESW, false, moves);
        addMoves(board, row, col, DIAG, false, moves);
        return moves;
    }

    @Override
    public boolean isPinned (int row, int col, int[] kPos, int[] dir, Board board) {
        return false;
    }
}
