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
    private boolean whiteCastled = false;
    private boolean blackCastled = false;
    
    public int[] enPassantTarget = null; // [row, col] of the square that can be captured en passant, or null if none
    public void setEnPassantTarget(int row, int col) {
        enPassantTarget = new int[]{row, col};
    }
    public void clearEnPassantTarget() {
        enPassantTarget = null;
    }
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
        Board b = new Board(piecesOnBoard);
        if (enPassantTarget != null) {
            b.setEnPassantTarget(enPassantTarget[0], enPassantTarget[1]);
        }
        return b;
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
                        if (color == piecesOnBoard[i][j].getColor() && !piecesOnBoard[i][j].getMoves(this, i, j, false).isEmpty()) {
                            // check for the same color; false == false; true == true
                            // this code will run if there is a move that can be played, ignoring king safety
                            for (int[] k: piecesOnBoard[i][j].getMoves(this, i, j, false)) {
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
                        if (color == piecesOnBoard[i][j].getColor() && !piecesOnBoard[i][j].getMoves(this, i, j, false).isEmpty()) {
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

        if(piece.isWhite() != isWhiteTurn()){
            return false;
        }

        // implement logic to filter through move options until it gets the proper one then makes changes on board
        String moveNotation = "";
        if (!(piece instanceof Pawn)) {
            moveNotation += piece.getType();
        }
        if(piece.getMoves(this, fromRow, fromCol, false).contains(new int[]{toRow, toCol})){
            // castling rook movement --> king movement handled in King.java
            if(piece instanceof King && Math.abs(toCol - fromCol) == 2){
                if(toCol == 6){ // kingside
                    Piece rook = getPieceAt(fromRow, 7);
                    piecesOnBoard[fromRow][5] = rook;
                    piecesOnBoard[fromRow][7] = null;
                    moveNotation = "O-O";
                    rook.setMoved(true);
                    if (piece.getColor() == 'w') {
                        whiteCastled = true;
                    } else {
                        blackCastled = true;
                    }
                } else if(toCol == 2){ // queenside
                    Piece rook = getPieceAt(fromRow, 0);
                    piecesOnBoard[fromRow][3] = rook;
                    piecesOnBoard[fromRow][0] = null;
                    moveNotation = "O-O-O";
                    rook.setMoved(true);
                    if (piece.getColor() == 'w') {
                        whiteCastled = true;
                    } else {
                        blackCastled = true;
                    }
                }
                moves.add(moveNotation);
                return true;
            }
            Piece captured = piecesOnBoard[toRow][toCol];

            // en passant: the captured pawn sits beside the start square
            if (piece instanceof Pawn && captured == null && fromCol != toCol) {
                captured = piecesOnBoard[fromRow][toCol];
                piecesOnBoard[fromRow][toCol] = null;
                if (captured != null) {
                    if (piece.getColor() == 'w') {
                        whiteCaptures.add(captured);
                    } else {
                        blackCaptures.add(captured);
                    }
                moveNotation = fromRow + 'x' + notation[toRow][toCol];
                moves.add(moveNotation);
                }
                piecesOnBoard[toRow][toCol] = piece;
                piecesOnBoard[fromRow][fromCol] = null;
                piece.setMoved(true);
                // update the target after the capture is handled
                clearEnPassantTarget();
                if (piece instanceof Pawn && Math.abs(toRow - fromRow) == 2) {
                    setEnPassantTarget((fromRow + toRow) / 2, fromCol);
                }
                return true;
            }
            if (captured != null) {
                if (piece.getColor() == 'w') {
                    whiteCaptures.add(captured);
                } else {
                    blackCaptures.add(captured);
                }
                moveNotation += 'x';
            }
            piecesOnBoard[toRow][toCol] = piece;
            piecesOnBoard[fromRow][fromCol] = null;
            piece.setMoved(true);
            // update the target after the capture is handled
            clearEnPassantTarget();
            if (piece instanceof Pawn && Math.abs(toRow - fromRow) == 2) {
                setEnPassantTarget((fromRow + toRow) / 2, fromCol);
            }
            moveNotation += notation[toRow][toCol];
            moves.add(moveNotation);
            return true;
        }
        return false;
    }

    @Override
    public boolean isWhiteTurn(){
        return turns % 2 != 0;
    }

    @Override
    public boolean isCheck(){
        for (int i = 0; i < piecesOnBoard.length; i++) {
            for (int j = 0; j < piecesOnBoard[i].length; j++) {
                if (piecesOnBoard[i][j] != null) {
                    if (isWhiteTurn() && !piecesOnBoard[i][j].isWhite()) { // white turn, black piece
                        for (int[] k: piecesOnBoard[i][j].getMoves(this, i, j, false)) {
                            if (piecesOnBoard[k[0]][k[1]] != null && piecesOnBoard[k[0]][k[1]].getCode().equals("wK")) {
                                return true;
                            }
                        }
                    } else if (!isWhiteTurn() && piecesOnBoard[i][j].isWhite()) { // black turn, white piece
                        for (int[] k: piecesOnBoard[i][j].getMoves(this, i, j, false)) {
                            if (piecesOnBoard[k[0]][k[1]] != null && piecesOnBoard[k[0]][k[1]].getCode().equals("bK")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * check if the piece at the coords is pinned
     * @param row row of piece
     * @param col col of piece
     * @return if the piece is pinned
     */
    public boolean isPinned (int row, int col, int[] dir) {
        Piece piece = getPieceAt(row, col);
        int[] kPos = getKPos(piece);
        return piece.isPinned(row, col, kPos, dir, this);
    }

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
