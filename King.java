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
    public List<int[]> getMoves(Board board, int row, int col, boolean ignorePin) {
        List<int[]> moves = new ArrayList<>();
        addMoves(board, row, col, NESW, false, moves, ignorePin);
        addMoves(board, row, col, DIAG, false, moves, ignorePin);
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
        


    /**
     * check if a square is targetted by any piece of the opposing color
     * @param row coords of square
     * @param col coords of square
     * @param board all the other pieces
     * @return if the square is controlled
     */
    public boolean isTargetted (int row, int col, Board board) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board.getPieceAt(i, j).getColor() != this.color && board.getPieceAt(i, j).getMoves(board, i, j, true).contains(new int[]{row, col})) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean isPinned (int row, int col, int[] kPos, int[] dir, Board board) {
        return false;
    }

}
