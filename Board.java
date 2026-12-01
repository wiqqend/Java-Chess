// Gets the current board state


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class Board implements ChessBackend{
    private String[] whiteCaptures = new String[15];
    private String[] blackCaptures = new String[15];

    // White Pieces, abbreviated
    private ArrayList<Piece> wP = new ArrayList<>(Arrays.asList(new Piece[]{
        new Pawn('w'), new Pawn('w'), new Pawn('w'), new Pawn('w'), 
        new Pawn('w'), new Pawn('w'), new Pawn('w'), new Pawn('w'), 
        new Rook('w'), new Knight('w'), new Bishop('w'), new Queen('w'), 
        new King('w'), new Bishop('w'), new Knight('w'), new Rook('w')
    }));

    // Black pieces, abbreviated
    private ArrayList<Piece> bP = new ArrayList<>(Arrays.asList(new Piece[]{
        new Pawn('b'), new Pawn('b'), new Pawn('b'), new Pawn('b'), 
        new Pawn('b'), new Pawn('b'), new Pawn('b'), new Pawn('b'), 
        new Rook('b'), new Knight('b'), new Bishop('b'), new Queen('b'), 
        new King('b'), new Bishop('b'), new Knight('b'), new Rook('b')
    }));

    private String[][] notation = {
        {"8A", "8B", "8C", "8D", "8E", "8F", "8G", "8H"},
        {"7A", "7B", "7C", "7D", "7E", "7F", "7G", "7H"}, 
        {"6A", "6B", "6C", "6D", "6E", "6F", "6G", "6H"},
        {"5A", "5B", "5C", "5D", "5E", "5F", "5G", "5H"},
        {"4A", "4B", "4C", "4D", "4E", "4F", "4G", "4H"},
        {"3A", "3B", "3C", "3D", "3E", "3F", "3G", "3H"},
        {"2A", "2B", "2C", "2D", "2E", "2F", "2G", "2H"},
        {"1A", "1B", "1C", "1D", "1E", "1F", "1G", "1H"}
    };

    private Piece[][] piecesOnBoard = {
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
        return false;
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
        return false;
    }

    @Override
    public boolean isStalemate(){
        return false;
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
