import java.util.List;

/**
 * Chess Piece
 */
public abstract class Piece {
    protected static final int[][] NESW = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    protected static final int[][] DIAG = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    protected final char color;
    protected boolean hasMoved = false;

    /**
     * Create a new piece
     * @param color the color of the piece
     */
    protected Piece(char color) {
        this.color = color;
    }

    /**
     * make a new piece, includes subclasses too!
     * @param color the color of the piece
     * @param type the type of the piece
     * @return the new piece
     */
     public static Piece create(char color, char type) {
        return switch (type) {
            case 'K' -> new King(color);
            case 'Q' -> new Queen(color);
            case 'R' -> new Rook(color);
            case 'B' -> new Bishop(color);
            case 'N' -> new Knight(color);
            default -> new Pawn(color);
        };
    }
    /**
     * get the color of the piece
     * @return color of the piece
     */
    public char getColor() {
        return Character.toLowerCase(color);
    }
    /**
     * if the piece is white
     * @return true if white, false if black
     */
    public boolean isWhite() {
        return color == 'w';
    }

    /**
     * if the peice has moved (useful for rooks and King for castling)
     * @return if piece has moved
     */
    public boolean hasMoved() {
        return hasMoved;
    }

    /**
     * set if you have moved
     * @param moved new value
     */
    public void setMoved(boolean moved) {
        hasMoved = moved;
    }
    /**
     * get the type of the piece (like K, Q, N, R, B)
     * @return piece type
     */
    public abstract char getType();
    /**
     * get the piece code like wP
     * @return code
     */
    public String getCode() {
        return "" + color + getType();
    }
    /**
     * given the board state, return all the moves that the piece at the corrds can do
     * @param board Board state
     * @param row rank coord
     * @param col file coord
     * @return the possible moves
     */
    public abstract List<int[]> getMoves(Board board, int row, int col);

    /**
     * make a copy of the piece, for encapsulation
     * @return dupllicate of the piece
     */
    public Piece copy() {
        Piece p = create(color, getType());
        p.hasMoved = hasMoved;
        return p;
    }
    /**
     * add all possible moves to a list
     * @param board the board
     * @param row the position y
     * @param col the position x
     * @param directions which directions can move in?
     * @param slide if the piece can slide?
     * @param moves list of moves to add to
     */
    protected void addMoves(Board board, int row, int col, int[][] directions, boolean slide, List<int[]> moves){
        // Implementation for adding moves based on the piece's movement rules
        for(int[] dir : directions){
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            while(newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8){
                Piece target = board.getPieceAt(newRow, newCol);
                Board temp = board.copy(); // the most useful method of all time oh my god
                temp.makeMove(row, col, newRow, newCol, true, 'N');
                if (!temp.isCheck(color)) { // cannot play any move that results in Check (on you)
                    // Board.isCheck(char color) checks if the <color> king is under attack
                    if(target == null){
                        moves.add(new int[]{newRow, newCol});
                    } else {
                        if(target.getColor() != this.color){
                            moves.add(new int[]{newRow, newCol});
                        }
                        break; // stops if hits a piece
                    }
                }

                if(!slide) break; // if the peice doesnt slide, stop after one move.
                newRow += dir[0];
                newCol += dir[1];
            }
       }
    }
}