// Gets the current board state


import java.util.List;
public class Board implements ChessBackend{
    private String[] whiteCaptures = new String[15];
    private String[] blackCaptures = new String[15];

    // White Pieces
    Pawn wp1 = new Pawn('w');
    Pawn wp2 = new Pawn('w');
    Pawn wp3 = new Pawn('w');
    Pawn wp4 = new Pawn('w');
    Pawn wp5 = new Pawn('w');
    Pawn wp6 = new Pawn('w');
    Pawn wp7 = new Pawn('w');
    Pawn wp8 = new Pawn('w');
    Rook wr1 = new Rook('w');
    Rook wr2 = new Rook('w');
    Bishop wb1 = new Bishop('w');
    Bishop wb2 = new Bishop('w');
    Knight wn1 = new Knight('w');
    Knight wn2 = new Knight('w');
    Queen wq1 = new Queen('w');
    King wk = new King('w');



    
    // Black pieces
    Pawn bp1 = new Pawn('b');
    Pawn bp2 = new Pawn('b');
    Pawn bp3 = new Pawn('b');
    Pawn bp4 = new Pawn('b');
    Pawn bp5 = new Pawn('b');
    Pawn bp6 = new Pawn('b');
    Pawn bp7 = new Pawn('b');
    Pawn bp8 = new Pawn('b');
    Rook br1 = new Rook('b');
    Rook br2 = new Rook('b');    
    Bishop bb1 = new Bishop('b');
    Bishop bb2 = new Bishop('b');
    Knight bn1 = new Knight('b');
    Knight bn2 = new Knight('b');
    Queen bq1 = new Queen('b');
    King bk = new King('b');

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
        {br1, bn1, bb1, bq1, bk, bb2, bn2, br2},
        {bp1, bp2, bp3, bp4, bp5, bp6, bp7, bp8}, 
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {wp1, wp2, wp3, wp4, wp5, wp6, wp7, wp8},
        {wr1, wn1, wb1, wq1, wk, wb2, wn2, wr2},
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
