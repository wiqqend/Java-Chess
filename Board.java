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
// Gets the current board state

import java.util.ArrayList;
import java.util.List;
/**
 * The game board
 */
public class Board implements ChessBackend{
    private final ArrayList<Piece> whiteCaptures = new ArrayList<>();
    private final ArrayList<Piece> blackCaptures = new ArrayList<>();
    private final ArrayList<String> moves = new ArrayList<>();
    
    public int[] enPassantTarget = null; // [row, col] of the square that can be captured en passant, or null if none
    /**
     * Mark a square as the en passant target. This is the square a pawn skipped over with a two square move.
     *
     * @param row the row of the skipped square
     * @param col the column of the skipped square
     */
    public void setEnPassantTarget(int row, int col) {
        enPassantTarget = new int[]{row, col};
    }
    /**
     * Clear the en passant target, so no pawn can capture en passant.
     */
    public void clearEnPassantTarget() {
        enPassantTarget = null;
    }
    /**
     * Check if a square is the current en passant target.
     *
     * @param row the row of the square
     * @param col the column of the square
     * @return true if the square is the en passant target
     */
    public boolean isEnPassantTarget(int row, int col) {
        return enPassantTarget != null && enPassantTarget[0] == row && enPassantTarget[1] == col;
    }

    public int turns = 1;

    private final String[][] notation = {
        {"a8", "b8", "c8", "d8", "e8", "f8", "g8", "h8"},
        {"a7", "b7", "c7", "d7", "e7", "f7", "g7", "h7"}, 
        {"a6", "b6", "c6", "d6", "e6", "f6", "g6", "h6"},
        {"a5", "b5", "c5", "d5", "e5", "f5", "g5", "h5"},
        {"a4", "b4", "c4", "d4", "e4", "f4", "g4", "h4"},
        {"a3", "b3", "c3", "d3", "e3", "f3", "g3", "h3"},
        {"a2", "b2", "c2", "d2", "e2", "f2", "g2", "h2"},
        {"a1", "b1", "c1", "d1", "e1", "f1", "g1", "h1"}
    };

    
    private final Piece[][] piecesOnBoard;

    /**
     * Create a default board
     */
    public Board () {
        piecesOnBoard = new Piece[][]{
            {new Rook('b'), new Knight('b'), new Bishop('b'), new Queen('b'),
            new King('b'),  new Bishop('b'), new Knight('b'), new Rook('b')},
            {new Pawn('b'), new Pawn('b'), new Pawn('b'), new Pawn('b'),
            new Pawn('b'), new Pawn('b'), new Pawn('b'), new Pawn('b')}, 
            new Piece[8], new Piece[8], new Piece[8], new Piece[8],
            {new Pawn('w'), new Pawn('w'), new Pawn('w'), new Pawn('w'),
            new Pawn('w'), new Pawn('w'), new Pawn('w'), new Pawn('w')},
            {new Rook('w'), new Knight('w'), new Bishop('w'), new Queen('w'),
            new King('w'), new Bishop('w'), new Knight('w'), new Rook('w')}
        };
    }

    /**
     * create a board with a piece configuration
     * @param pOnBoard layout of pieces
     * @param turns the turn count to start at, odd numbers are white's turn
     */
    public Board (Piece[][] pOnBoard, int turns) {
        piecesOnBoard = new Piece[8][8];
        for (int i = 0; i < pOnBoard.length; i++) {
            for (int j = 0; j < pOnBoard[i].length; j++) {
                if (pOnBoard[i][j] != null) {
                    piecesOnBoard[i][j] = pOnBoard[i][j].copy();
                }
            }
        }
        this.turns = turns;
    }

    /**
     * duplicate the board, useful for testing future moves
     * @return a new board with the same pieces, turn count and en passant target
     */
    public Board copy () {
        Board b = new Board(piecesOnBoard, turns);
        if (enPassantTarget != null) {
            b.setEnPassantTarget(enPassantTarget[0], enPassantTarget[1]);
        }
        b.turns = turns;
        return b;
    }

    //gets game state of board 
    /**
     * Get the piece on a square.
     *
     * @param row the row, where 0 is the top of the board (black's back row)
     * @param col the column, where 0 is the a file
     * @return the piece on the square, or null if the square is empty
     */
    @Override
    public Piece getPieceAt(int row, int col){
        return piecesOnBoard[row][col];
    }

    /**
     * Remove the piece at the pos, DANGER USE CAREFULLY
     * @param row the row of the square
     * @param col the column of the square
     */
    public void removePieceAt (int row, int col) {
        piecesOnBoard[row][col] = null;
    }
    
    /**
     * Put a piece on a square and replace whatever was there. This does not record a move, so use it carefully.
     *
     * @param row the row of the square
     * @param col the column of the square
     * @param p the piece to place, or null to empty the square
     */
    public void setPieceAt (int row, int col, Piece p) {
    piecesOnBoard[row][col] = p;
}
    /**
     * Check if a color has at least one legal move. When the player is in check, a move only counts if it gets the king out of check.
     *
     * @param color 'w' for white or 'b' for black
     * @return true if that color has a legal move
     */
    @Override
    public boolean hasLegalMoves(char color){
        // needs to check if (any moves are legal) and if (any moves stop check)
        for (int i = 0; i < piecesOnBoard.length; i++) {
            for (int j = 0; j < piecesOnBoard[i].length; j++) {
                if (piecesOnBoard[i][j] != null) { // prerequisite condition to avoid NullPointerException
                    List<int[]> pMoves = piecesOnBoard[i][j].getMoves(this, i, j, false);
                    if (color == piecesOnBoard[i][j].getColor() && !pMoves.isEmpty()) {
                        // check for the same color; false == false; true == true
                        // this code will run if there is a move that can be played, ignoring king safety
                        if (isCheck()) {
                            for (int[] k: pMoves) {
                                Board temp = this.copy();// SADLY I COULD NOT THINK OF A WAY TO DO THIS WITHOUT SIMULATING A MOVE
                                temp.makeMove(i, j, k[0], k[1], ' ', true);
                                //System.out.println((temp.isWhiteTurn()) ? "white turn in the temp" : "black trun in the temp");
                                if (!temp.isCheck()) { // only if the move stopped check
                                    return true;
                                }
                            }
                        } else {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Try to move a piece. The move must be one of the piece's moves, and it must be that color's turn. This also handles castling (the rook moves too), en passant (the passed pawn is removed), captures, promotion and the move notation. For a real move it adds one to the turn count and adds + or # to the notation if the move gives check or checkmate.
     *
     * @param fromRow the row the piece starts on
     * @param fromCol the column the piece starts on
     * @param toRow the row the piece moves to
     * @param toCol the column the piece moves to
     * @param promotion the piece a pawn becomes on the last row ('Q', 'R', 'B' or 'N'), any other character gives a queen
     * @param isSimulation true if the move is only a test, so the turn does not change
     * @return true if the move was made, false if it was not allowed
     */
    @Override
    public boolean makeMove(int fromRow, int fromCol, int toRow, int toCol, char promotion, boolean isSimulation){
        Piece piece = getPieceAt(fromRow, fromCol);
        if(piece == null){
            return false;
        }

        if(piece.isWhite() != isWhiteTurn()){
            return false;
        }

        // implement logic to filter through move options until it gets the proper one then makes changes on board
        String moveNotation = "";
        for(int[] move : piece.getMoves(this, fromRow, fromCol, isSimulation)){            
            if(move[0] == toRow && move[1] == toCol){
                boolean castling = piece instanceof King && Math.abs(toCol - fromCol) == 2;
                if (!castling && !(piece instanceof Pawn)) {
                    moveNotation += piece.getType();
                }
                // castling rook movement --> king movement handled in King.java
                if(castling){
                    if(toCol == 6){ // kingside
                        Piece rook = getPieceAt(fromRow, 7);
                        piecesOnBoard[fromRow][5] = rook;
                        removePieceAt(fromRow, 7);
                        moveNotation = "O-O";
                        rook.setMoved(true);
                    } else if(toCol == 2){ // queenside
                        Piece rook = getPieceAt(fromRow, 0);
                        piecesOnBoard[fromRow][3] = rook;
                        removePieceAt(fromRow, 0);
                        moveNotation = "O-O-O";
                        rook.setMoved(true);
                    }
                }
                Piece captured = piecesOnBoard[toRow][toCol];

                // en passant: the captured pawn sits beside the start square
                if (piece instanceof Pawn && captured == null && fromCol != toCol) {
                    captured = piecesOnBoard[fromRow][toCol];
                    removePieceAt(fromRow, toCol);
                }

                if (captured != null) {
                    if (piece.getColor() == 'w') {
                        whiteCaptures.add(captured);
                    } else {
                        blackCaptures.add(captured);
                    }
                    if (piece instanceof Pawn) {
                        moveNotation += notation[fromRow][fromCol].charAt(0); // pawn capture is like exd6
                    }
                    moveNotation += 'x';
                }

                piecesOnBoard[toRow][toCol] = piece;
                removePieceAt(fromRow, fromCol);
                piece.setMoved(true);

                // swaps pawns during promotion
                boolean promoting = piece instanceof Pawn && (toRow == 0 || toRow == 7);
                char promoted = ' ';

                if(promoting){
                    promoted = Character.toUpperCase(promotion);
                    // If no input is entered make a queen;
                    if(promoted != 'Q' && promoted != 'R' && promoted != 'B' && promoted != 'N'){
                        promoted = 'Q';
                    }

                    Piece newPiece = Piece.create(piece.getColor(), promoted);
                    newPiece.setMoved(true);
                    piecesOnBoard[toRow][toCol] = newPiece;
                }

                // update the target after the capture is handled
                clearEnPassantTarget();
                if (piece instanceof Pawn && Math.abs(toRow - fromRow) == 2) {
                    setEnPassantTarget((fromRow + toRow) / 2, fromCol);
                }
                if (!castling) {
                    moveNotation += notation[toRow][toCol];
                }

                if(promoting){
                    moveNotation += "=" + promoted;
                }

                if (!isSimulation) { // Claude used to debug
                    turns++;
                    if (isCheckmate()) {
                        moveNotation += "#";
                    } else if (isCheck()) {
                        moveNotation += "+";
                    }
                    System.out.println(moveNotation);
                }
                moves.add(moveNotation);
                return true;
            }
        }
        return false;
    }

    /**
     * Check whose turn it is. White moves on odd turn numbers.
     *
     * @return true if it is white's turn
     */
    @Override
    public boolean isWhiteTurn(){
        return turns % 2 != 0;
    }

    /**
     * Check if the player to move is in check.
     *
     * @return true if that player's king is under attack
     */
    @Override
    public boolean isCheck(){
        int[] kPos = getKPos(new Pawn((isWhiteTurn()) ? 'w' : 'b'));
        return new King((isWhiteTurn()) ? 'w' : 'b').isTargetted(kPos[0], kPos[1], this);
    }

    /**
     * check if the piece at the coords is pinned
     * @param row row of piece
     * @param col col of piece
     * @param dir the direction the piece wants to move in, as {rowChange, colChange}
     * @return if the piece is pinned
     */
    public boolean isPinned (int row, int col, int[] dir) {
        Piece piece = getPieceAt(row, col);
        int[] kPos = getKPos(piece);
        return piece.isPinned(row, col, kPos, dir, this);
    }

    /**
     * Find the king that has the same color as the given piece.
     *
     * @param piece any piece of the color whose king is wanted
     * @return the position of that king, as {row, col}
     */
    public int[] getKPos (Piece piece) {
        int[] kPos = new int[2];
        for (int i = 0; i < piecesOnBoard.length; i++) {
            for (int j = 0; j < piecesOnBoard[i].length; j++) {
                if (getPieceAt(i, j) != null && getPieceAt(i, j).getCode().equals(piece.getColor() + "K")) {
                    kPos[0] = i; kPos[1] = j;
                }
            }
        }
        return kPos;
    }

    /**
     * Check for checkmate.
     *
     * @return true if the player to move is in check and has no legal moves
     */
    @Override
    public boolean isCheckmate(){
        return isCheck() && !hasLegalMoves((isWhiteTurn()) ? 'w' : 'b'); // true if IN check AND NOT having legal moves
    }

    /**
     * Check for stalemate.
     *
     * @return true if the player to move is not in check and has no legal moves
     */
    @Override
    public boolean isStalemate(){
        return !isCheck() && !hasLegalMoves((isWhiteTurn()) ? 'w' : 'b'); // true if NOT in check AND NOT having legal moves
    }

    // slight reach goal
    /**
     * Undo the last move. This is not built yet.
     *
     * @return always false
     */
    @Override
    public boolean undo(){
        return false;
    }

    /**
     * Get the move history in chess notation, such as e4 or Nf3.
     *
     * @return the list of moves in the order they were played
     */
    @Override
    public List<String> getMoveHistory(){
        return moves;
    }

    /**
     * Get the pieces that one player has captured.
     *
     * @param byWhite true for the pieces white captured, false for the pieces black captured
     * @return the list of captured pieces
     */
    @Override
    public List<Piece> getCapturedPieces(boolean byWhite){
        if (byWhite) {
            return whiteCaptures;
        } else {
            return blackCaptures;
        }
    }

    //Returns piece's unicode values
    /**
     * Get the chess symbol for a piece.
     *
     * @param piece the piece code, like wP or bN
     * @return the unicode symbol, or an empty string if the code is not known
     */
    public String getPieceUnicode(String piece){
        return switch(piece) {
            case "wP" -> "\u2659";
            case "wN" -> "\u2658";
            case "wB" -> "\u2657";
            case "wR" -> "\u2656";
            case "wQ" -> "\u2655";
            case "wK" -> "\u2654";
            case "bP" -> "\u265F";
            case "bN" -> "\u265E";
            case "bB" -> "\u265D";
            case "bR" -> "\u265C";
            case "bQ" -> "\u265B";
            case "bK" -> "\u265A";
            default -> "";
        };
    }
}
