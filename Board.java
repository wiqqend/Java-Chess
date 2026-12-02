// Gets the current board state


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/**
 * The game board
 */
public class Board implements ChessBackend{
    private String[] whiteCaptures = new String[15];
    private String[] blackCaptures = new String[15];

    // White Pieces, abbreviated
    private final ArrayList<Piece> wP = new ArrayList<>(Arrays.asList(new Piece[]{
        new Pawn('w'), new Pawn('w'), new Pawn('w'), new Pawn('w'), 
        new Pawn('w'), new Pawn('w'), new Pawn('w'), new Pawn('w'), 
        new Rook('w'), new Knight('w'), new Bishop('w'), new Queen('w'), 
        new King('w'), new Bishop('w'), new Knight('w'), new Rook('w')
    }));

    // Black pieces, abbreviated
    private final ArrayList<Piece> bP = new ArrayList<>(Arrays.asList(new Piece[]{
        new Pawn('b'), new Pawn('b'), new Pawn('b'), new Pawn('b'), 
        new Pawn('b'), new Pawn('b'), new Pawn('b'), new Pawn('b'), 
        new Rook('b'), new Knight('b'), new Bishop('b'), new Queen('b'), 
        new King('b'), new Bishop('b'), new Knight('b'), new Rook('b')
    }));

    private final String[][] notation = {
        {"A8", "B8", "C8", "D8", "E8", "F8", "G8", "H8"},
        {"A7", "B7", "C7", "D7", "E7", "F7", "G7", "H7"}, 
        {"A6", "B6", "C6", "D6", "E6", "F6", "G6", "H6"},
        {"A5", "B5", "C5", "D5", "E5", "F5", "G5", "H5"},
        {"A4", "B4", "C4", "D4", "E4", "F4", "G4", "H4"},
        {"A3", "B3", "C3", "D3", "E3", "F3", "G3", "H3"},
        {"A2", "B2", "C2", "D2", "E2", "F2", "G2", "H2"},
        {"A1", "B1", "C1", "D1", "E1", "F1", "G1", "H1"}
    };

    private final Piece[][] piecesOnBoard = {
        {bP.get(8), bP.get(9), bP.get(10), bP.get(11), bP.get(12), bP.get(13), bP.get(14), bP.get(15)},
        {bP.get(0), bP.get(1), bP.get(2), bP.get(3), bP.get(4), bP.get(5), bP.get(6), bP.get(7)}, 
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {wP.get(0), wP.get(1), wP.get(2), wP.get(3), wP.get(4), wP.get(5), wP.get(6), wP.get(7)},
        {wP.get(8), wP.get(9), wP.get(10), wP.get(11), wP.get(12), wP.get(13), wP.get(14), wP.get(15)}
    };

    //gets game state of board 
    @Override
    public Piece getPieceAt(int row, int col){
        return piecesOnBoard[row][col];
    }
    
    @Override
    public boolean hasLegalMoves(char color){
        if (isCheck()) {
            // this logic will be harder
            // needs to check if (any moves are legal) and if (any moves stop check)
            // so perhaps a Board.copy() method so we can test a move without affecting the main board
            return true;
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
        for(int[] move : piece.getMoves(this, fromRow, fromCol)){
            if(move[0] == toRow && move[1] == toCol){
                piecesOnBoard[toRow][toCol] = piece;
                piecesOnBoard[fromRow][fromCol] = null;
                piece.setMoved(true);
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

    @Override
    public void newGame(){

    }

    // slight reach goal
    @Override
    public boolean undo(){
        return false;
    }

    @Override
    public List<String> getMoveHistory(){
        return null;
    }

    @Override
    public List<String> getCapturedPieces(boolean byWhite){
        return null;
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
