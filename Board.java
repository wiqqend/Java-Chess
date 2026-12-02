// Gets the current board state


import java.util.List;
/**
 * The game board
 */
public class Board implements ChessBackend{

    int turns = 1;

    private String[] whiteCaptures = new String[15];
    private String[] blackCaptures = new String[15];

    private String[][] notation = {
        {"A8", "B8", "C8", "D8", "E8", "F8", "G8", "H8"},
        {"A7", "B7", "C7", "D7", "E7", "F7", "G7", "H7"}, 
        {"A6", "B6", "C6", "D6", "E6", "F6", "G6", "H6"},
        {"A5", "B5", "C5", "D5", "E5", "F5", "G5", "H5"},
        {"A4", "B4", "C4", "D4", "E4", "F4", "G4", "H4"},
        {"A3", "B3", "C3", "D3", "E3", "F3", "G3", "H3"},
        {"A2", "B2", "C2", "D2", "E2", "F2", "G2", "H2"},
        {"A1", "B1", "C1", "D1", "E1", "F1", "G1", "H1"}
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

        if(piece.isWhite() != isWhiteTurn()){
            return false;
        }

        // implement logic to filter through move options until it gets the proper one then makes changes on board
        for(int[] move : piece.getMoves(this, fromRow, fromCol)){
            if(move[0] == toRow && move[1] == toCol){
                // default move
                // Castling will go here
                piecesOnBoard[toRow][toCol] = piece;
                piecesOnBoard[fromRow][fromCol] = null;
                piece.setMoved(true);
                turns++;
                return true;
            }
        }
        return false;
    };

    @Override
    public boolean isWhiteTurn(){
        if(turns % 2 != 0){
            return true;
        }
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
