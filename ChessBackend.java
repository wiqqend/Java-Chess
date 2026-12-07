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
import java.util.List;

/**
 * framework for a chess game-state
 */
public interface ChessBackend {
    /**
     * gets the piece at the specific square
     * @param row the rank on the board
     * @param col the file on the board
     * @return the piece on that tile
     */
    Piece getPieceAt(int row, int col);
    /**
     * check if a player has any legal moves
     * @param color which player
     * @return if they have legal moves
     */
    boolean hasLegalMoves(char color);
    /**
     * Move a piece
     * @param fromRow Start rank
     * @param fromCol Start file
     * @param toRow End rank
     * @param toCol End file
     * @param promotion if the piece is a pawn, then what piece it promotes into
     * @param isSimulation true if this move is only a test, so the turn does not change and no notation is made
     * @return success
     */
    boolean makeMove(int fromRow, int fromCol, int toRow, int toCol, char promotion, boolean isSimulation);
    /**
     * if the turn is white's
     * @return if the turn is white's
     */
    boolean isWhiteTurn();
    /**
     * if the player to move is in check (king under attack)
     * @return if the player to move is in check
     */
    boolean isCheck();
    /**
     * check for if the player to move is in check and cannot escape
     * @return if the player to move is in checkmate
     */
    boolean isCheckmate();
    /**
     * check for a stalemate
     * @return if there are no legal moves yet also not in check
     */
    boolean isStalemate();
    /**
     * revert the last move
     * @return success
     */
    boolean undo();
    /**
     * get the move history of the game
     * @return move history of the game
     */
    List<String> getMoveHistory();
    /**
     * get the list of captured pieces for a particular player
     * @param byWhite the player in question
     * @return the captured pieces
     */
    List<Piece> getCapturedPieces(boolean byWhite);
}
