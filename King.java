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
        addMoves(board, row, col, NESW, true, moves);
        addMoves(board, row, col, DIAG, true, moves);        
        return moves;
    }
}
