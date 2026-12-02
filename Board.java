// Gets the current board state

import java.util.ArrayList;
import java.util.List;
/**
 * The game board
 */
public class Board implements ChessBackend{
    private ArrayList<Piece> whiteCaptures = new ArrayList<>();
    private ArrayList<Piece> blackCaptures = new ArrayList<>();
    private ArrayList<String> moves = new ArrayList<>();
    
    public int[] enPassantTarget = null; // [row, col] of the square that can be captured en passant, or null if none
    public void setEnPassantTarget(int row, int col) {
        enPassantTarget = new int[]{row, col};
    }
    public void clearEnPassantTarget() {
        enPassantTarget = null;
    }
    public int[] getEnPassantTarget() {
        return enPassantTarget;
    }
    public boolean isEnPassantTarget(int row, int col) {
        return enPassantTarget != null && enPassantTarget[0] == row && enPassantTarget[1] == col;
    }
    public boolean isEnPassantCapture(int fromRow, int fromCol, char color) {
        if (enPassantTarget == null) {
            return false;
        }
        // check if the move is a diagonal move to the en passant target square
        int toRow = enPassantTarget[0];
        int toCol = enPassantTarget[1];
        return Math.abs(fromCol - toCol) == 1 && fromRow + (color == 'w' ? 1 : -1) == toRow && toRow == enPassantTarget[0] && toCol == enPassantTarget[1];
    }
    public void handleEnPassantCapture(int fromRow, int fromCol, int toRow, int toCol) {
        if (isEnPassantCapture(fromRow, fromCol, toRow, toCol)) {
            // remove the captured pawn
            int capturedPawnRow = fromRow; // the captured pawn is on the same row as the moving pawn
            int capturedPawnCol = toCol; // the captured pawn is in the column of the destination square
            piecesOnBoard[capturedPawnRow][capturedPawnCol] = null;
        }
    }
    

    private String[][] notation = {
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
     */
    public Board (Piece[][] pOnBoard) {
        piecesOnBoard = new Piece[8][8];
        for (int i = 0; i < pOnBoard.length; i++) {
            for (int j = 0; j < pOnBoard[i].length; j++) {
                if (pOnBoard[i][j] != null) {
                    piecesOnBoard[i][j] = pOnBoard[i][j].copy();
                }
            }
        }
    }

    /**
     * duplicate the board, useful for testing future moves
     * @return
     */
    public Board copy () {
        return new Board(piecesOnBoard);
    }

    //gets game state of board 
    @Override
    public Piece getPieceAt(int row, int col){
        return piecesOnBoard[row][col];
    }
    
    @Override
    public boolean hasLegalMoves(char color){
        if (isCheck()) {
            // needs to check if (any moves are legal) and if (any moves stop check)
            for (int i = 0; i < piecesOnBoard.length; i++) {
                for (int j = 0; j < piecesOnBoard[i].length; j++) {
                    if (piecesOnBoard[i][j] != null) { // prerequisite condition to avoid NullPointerException
                        if (color == piecesOnBoard[i][j].getColor() && !piecesOnBoard[i][j].getMoves(this, i, j).isEmpty()) {
                            // check for the same color; false == false; true == true
                            // this code will run if there is a move that can be played, ignoring king safety
                            for (int[] k: piecesOnBoard[i][j].getMoves(this, i, j)) {
                                Board temp = this.copy();
                                temp.makeMove(i, j, k[0], k[1], 'R');
                                if (!temp.isCheck()) { // only if the move stopped check
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        } else {
            // loop through the board
            // for each piece of the player to move
            // if there is even one legal move return true
            for (int i = 0; i < piecesOnBoard.length; i++) {
                for (int j = 0; j < piecesOnBoard[i].length; j++) {
                    if (piecesOnBoard[i][j] != null) { // prerequisite condition to avoid NullPointerException
                        if (color == piecesOnBoard[i][j].getColor() && !piecesOnBoard[i][j].getMoves(this, i, j).isEmpty()) {
                            // check for the same color; false == false; true == true
                            return true;
                        }
                    }
                }
            }
            // if this point has been reached, no legal moves
            return false;
        }
    }

    @Override
    public boolean makeMove(int fromRow, int fromCol, int toRow, int toCol, char promotion){
        Piece piece = getPieceAt(fromRow, fromCol);
        if(piece == null){
            return false;
        }

        // implement logic to filter through move options until it gets the proper one then makes changes on board
        String moveNotation = "";
        if (!(piece instanceof Pawn)) {
            moveNotation += piece.getType();
        }
        for(int[] move : piece.getMoves(this, fromRow, fromCol)){
            if(move[0] == toRow && move[1] == toCol){
                // default move
                // Castling will go here
                if (piecesOnBoard[toRow][toCol] != null) { // record captures
                    if (isWhiteTurn()) {
                        whiteCaptures.add(piecesOnBoard[toRow][toCol]);
                        moveNotation += 'x';
                    }
                }
                piecesOnBoard[toRow][toCol] = piece;
                piecesOnBoard[fromRow][fromCol] = null;
                piece.setMoved(true);
                moveNotation += notation[toRow][toCol];
                moves.add(moveNotation);
                return true;
            }
        }
        return false;
    };

    @Override
    public boolean isWhiteTurn(){
        return false;
    }

    @Override
    public boolean isCheck(){
        return false;
    }

    @Override
    public boolean isCheckmate(){
        return isCheck() && !hasLegalMoves((isWhiteTurn()) ? 'w' : 'b'); // true if IN check AND NOT having legal moves
    }

    @Override
    public boolean isStalemate(){
        return !isCheck() && !hasLegalMoves((isWhiteTurn()) ? 'w' : 'b'); // true if NOT in check AND NOT having legal moves
    }

    // slight reach goal
    @Override
    public boolean undo(){
        return false;
    }

    @Override
    public List<String> getMoveHistory(){
        return moves;
    }

    @Override
    public List<Piece> getCapturedPieces(boolean byWhite){
        if (byWhite) {
            return whiteCaptures;
        } else {
            return blackCaptures;
        }
    }

    //Returns piece's unicode values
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
