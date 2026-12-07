/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.
Jacob Hartzell, 12/7
Naphtali Rutzky, 12/7
Eva Pathak, 12/7
Chandler Thompson, 12/7
*/
// JavaDoc comments were written with the help of Claude
import java.util.ArrayList;
import java.util.List;
public class King extends Piece{
    /**
     * Create a new king.
     *
     * @param color the color of the piece, 'w' or 'b'
     */
    public King(char color) { 
        super(color); 
    }
    /**
     * Get the type letter of this piece.
     *
     * @return 'K' for a king
     */
    @Override 
    public char getType() {
        return 'K';
    }


    /**
     * Get every square the king can move to, including castling. Castling is only offered when the king and rook have not moved, the squares between them are empty, the king is not in check and the king does not cross an attacked square. Squares that are attacked are removed from the normal moves.
     *
     * @param board the current board
     * @param row the row of this piece
     * @param col the column of this piece
     * @param ignoreChecks true to skip every safety check, which is used when testing which squares are attacked so it does not loop forever
     * @return a list of destinations, each one as {row, col}
     */
    @Override
    public List<int[]> getMoves(Board board, int row, int col, boolean ignoreChecks) {
        List<int[]> moves = new ArrayList<>(); // for King alone I will use ignorePin to be ignoreChecks instead.
        addMoves(board, row, col, NESW, false, moves, ignoreChecks);
        addMoves(board, row, col, DIAG, false, moves, ignoreChecks);
        // claude used to help debug an error regarding a missing ! which was causing the king to be able to castle out of check, but it was actually a different error that was causing the issue. The ! is still needed though.
        if(!hasMoved() && (ignoreChecks || !isTargetted(row, col, board))) { // must neither have moved nor be in check
            if ((board.getPieceAt(row, 7) instanceof Rook) && !(board.getPieceAt(row,7).hasMoved() )) { // short
                if(board.getPieceAt(row, 5) == null && board.getPieceAt(row, 6) == null) {
                    if (ignoreChecks || !isTargetted(row, 5, board)) moves.add(new int[]{row, 6});
                }
            }
            if ((board.getPieceAt(row, 0) instanceof Rook) && !(board.getPieceAt(row,0).hasMoved() )) { // long
                if(board.getPieceAt(row, 1) == null && board.getPieceAt(row, 2) == null && board.getPieceAt(row, 3) == null) {
                    if (ignoreChecks || !isTargetted(row, 3, board)) moves.add(new int[]{row, 2});
                }
            }
        }
        // block moves that would be a check
        for (int i = 0; i < moves.size(); i++) {
            if (!ignoreChecks && isTargetted(moves.get(i)[0], moves.get(i)[1], board)) {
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
        Board temp = board.copy(); // remove the King from consideration so ( Ra1 and Ka6 ) doesn't allow Ka7
        temp.removePieceAt(temp.getKPos(new Pawn(color))[0], temp.getKPos(new Pawn(color))[1]);
        temp.setPieceAt(row, col, new Pawn(color));
        
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) { // does not infinitely loop because of KING ignrorePin meaning ignoreChecks instead bc kings can never be pinned
                Piece piece = temp.getPieceAt(i, j);
                if (piece != null && (piece.getColor() != this.color)) { // skips pawns because they are handled above
                    for (int[] k: piece.getMoves(temp, i, j, true)) {
                        if (k[0] == row && k[1] == col) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    /**
     * A king can never be pinned.
     *
     * @param row the row of the king
     * @param col the column of the king
     * @param kPos the position of the king, as {row, col}
     * @param dir the direction of the move, as {rowChange, colChange}
     * @param board the current board
     * @return always false
     */
    @Override
    public boolean isPinned (int row, int col, int[] kPos, int[] dir, Board board) {
        return false;
    }

}
