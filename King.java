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
        List<int[]> moves = new ArrayList<>(); // for King alone I will use ignorePin to be ignoreChecks instead.
        addMoves(board, row, col, NESW, false, moves, ignorePin);
        addMoves(board, row, col, DIAG, false, moves, ignorePin);
        if(!hasMoved() && (ignorePin || !isTargetted(row, col, board))) { // must neither have moved nor be in check
            if ((board.getPieceAt(row, 7) instanceof Rook) && !(board.getPieceAt(row,7).hasMoved() )) { // short
                if(board.getPieceAt(row, 5) == null && board.getPieceAt(row, 6) == null) {
                    if (ignorePin || !isTargetted(row, 5, board)) moves.add(new int[]{row, 6});
                }
            }
            if ((board.getPieceAt(row, 0) instanceof Rook) && !(board.getPieceAt(row,0).hasMoved() )) { // long
                if(board.getPieceAt(row, 1) == null && board.getPieceAt(row, 2) == null && board.getPieceAt(row, 3) == null) {
                    if (ignorePin || isTargetted(row, 3, board)) moves.add(new int[]{row, 2});
                }
            }
        }
        // block moves that would be a check
        for (int i = 0; i < moves.size(); i++) {
            if (!ignorePin && isTargetted(row + moves.get(i)[0], col + moves.get(i)[1], board)) {
                moves.remove(i);
                i--;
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
            for (int j = 0; j < 8; j++) { // does not infinitely loop because of KING ignrorePin meaning ignoreChecks instead bc kings can never be pinned
                Piece piece = board.getPieceAt(i, j);
                if (piece != null && (piece.getColor() != this.color)) {
                    for (int[] k: piece.getMoves(board, i, j, true)) {
                        if (k[0] == row && k[1] == col) {
                            return true;
                        }
                    }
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
