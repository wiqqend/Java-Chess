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
    
    // Black pieces
    Pawn bp1 = new Pawn('b');
    Pawn bp2 = new Pawn('b');
    Pawn bp3 = new Pawn('b');
    Pawn bp4 = new Pawn('b');
    Pawn bp5 = new Pawn('b');
    Pawn bp6 = new Pawn('b');
    Pawn bp7 = new Pawn('b');
    Pawn bp8 = new Pawn('b');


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
        {null, null, null, null, null, null, null, null},
        {bp1, bp2, bp3, bp4, bp5, bp6, bp7, bp8}, 
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {null, null, null, null, null, null, null, null},
        {wp1, wp2, wp3, wp4, wp5, wp6, wp7, wp8},
        {null, null, null, null, null, null, null, null}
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
        if("wP".equals(piece)){
            return "\u2659";
        }else if ("bP".equals(piece)){
            return "\u265F";
        }else{
            return "";
        }
    }
}
