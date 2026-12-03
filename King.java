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
        if(!hasMoved()) {
            if ((board.getPieceAt(row, 7) instanceof Rook) && !(board.getPieceAt(row,7).hasMoved() )) {
                if(board.getPieceAt(row, 5) == null && board.getPieceAt(row, 6) == null) {
                    moves.add(new int[]{row, 6});
                    
                }
            }
            if ((board.getPieceAt(row, 0) instanceof Rook) && !(board.getPieceAt(row,0).hasMoved() )) {
                if(board.getPieceAt(row, 1) == null && board.getPieceAt(row, 2) == null && board.getPieceAt(row, 3) == null) {
                    moves.add(new int[]{row, 2});
                }

            }
        }
        
        
        return moves;
    }
        


    @Override
    public boolean isPinned (int row, int col, int[] kPos, int[] dir, Board board) {
        return false;
    }

}
