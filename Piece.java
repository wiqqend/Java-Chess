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
 * Chess Piece
 */
public abstract class Piece implements Comparable<Piece>{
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
     * get point values of pieces and return them
     * @return 1 for a pawn, 3 for a knight or bishop, 5 for a rook, 9 for a queen and 0 for a king
     */
    public int getValue() {
        return switch (getType()){
            case 'P' -> 1;
            case 'N', 'B' -> 3;
            case 'R' -> 5;
            case 'Q' -> 9;
            default -> 0;
        };
    }

    /**
     * get the piece code like wP
     * @return code
     */
    public String getCode() {
        return "" + color + getType();
    }

    // compareTo Override for sorting the pieces within the capure row of the sidebar
    /**
     * Compare two pieces by point value, then by type letter. This is used to sort the captured pieces in the sidebar.
     *
     * @param other the piece to compare with
     * @return a negative number, zero or a positive number if this piece sorts before, equal to or after the other piece
     */
    @Override
    public int compareTo(Piece other){
        int byValue = Integer.compare(getValue(), other.getValue());
        if(byValue != 0){
            return byValue;
        }
        return Character.compare(getType(), other.getType());
    }

    /**
     * given the board state, return all the moves that the piece at the corrds can do
     * @param board Board state
     * @param row rank coord
     * @param col file coord
     * @param ignorePin whether or not to ignore pins
     * @return the possible moves
     */
    public abstract List<int[]> getMoves(Board board, int row, int col, boolean ignorePin);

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
     * @param ignorePin whether or not to ignore pins
     */
    protected void addMoves(Board board, int row, int col, int[][] directions, boolean slide, List<int[]> moves, boolean ignorePin){
        // Implementation for adding moves based on the piece's movement rules
        for(int[] dir : directions){
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            while(newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8){
                Piece target = board.getPieceAt(newRow, newCol);
                // now check for a pin
                if (!board.isPinned(row, col, dir) || ignorePin) {
                    if(target == null){
                        moves.add(new int[]{newRow, newCol});
                    } else {
                        if(target.getColor() != this.color){
                            moves.add(new int[]{newRow, newCol});
                        }
                        break; // stops if hits a piece
                    }
                } else {
                    break; // no need to continue if the piece is pinned; all moves in this direction will have the same result
                }
                if(!slide) break; // if the peice doesnt slide, stop after one move.
                newRow += dir[0];
                newCol += dir[1];
            }
        }
        // remove all moves that do not stop check, if in check.
        if (!ignorePin && board.isCheck()) {
            for (int i = 0; i < moves.size(); i++) {
                Board temp = board.copy();
                temp.makeMove(row, col, moves.get(i)[0], moves.get(i)[1], ' ', true);
                if (temp.isCheck()) { // if the move did not stop check
                    moves.remove(i);
                    i--;
                }
            }
        }
    }

    /**
     * Check if the piece is currently pinned
     * @param row self-explanatory
     * @param col self-explanatory
     * @param kPos position of king
     * @param dir direction of movement
     * @param board all the other pieces
     * @return if pinned
     */
    public abstract boolean isPinned (int row, int col, int[] kPos, int[] dir, Board board);

    /**
     * Check to see if pinning the piece is even possible (piece can see the king on one straightaway, nothing in between)
     * @param row coords of piece
     * @param col corrds of piece
     * @param kPos pos of king
     * @param board the board with positions of all the other pieces
     * @return if the piece can be pinned
     */
    public boolean canBePinned (int row, int col, int[] kPos, Board board) {
        if (row == kPos[0]) { // same row, left/right
            if (col < kPos[1]) { // to the left of the king
                for (int i = col + 1; i <= kPos[1]; i++) { // piece a1, king e1 -> b1, c1, d1, e1
                    if (board.getPieceAt(row, i) != null) {
                        return board.getPieceAt(row, i).getCode().equals(this.color + "K");
                    }
                }
            } else { // to the right of the king
                for (int i = col - 1; i >= kPos[1]; i--) { // piece h1, king e1 -> g1, f1, e1
                    if (board.getPieceAt(row, i) != null) {
                        return board.getPieceAt(row, i).getCode().equals(this.color + "K");
                    }
                }
            }
        } else if (col == kPos[1]) { // same column, up/down
            if (row < kPos[0]) { // above the king
                for (int i = row + 1; i <= kPos[0]; i++) {
                    if (board.getPieceAt(i, col) != null) {
                        return board.getPieceAt(i, col).getCode().equals(this.color + "K");
                    }
                }
            } else { // below the king
                for (int i = row - 1; i >= kPos[0]; i--) {
                    if (board.getPieceAt(i, col) != null) {
                        return board.getPieceAt(i, col).getCode().equals(this.color + "K");
                    }
                }
            }
        } else if (row - kPos[0] == col - kPos[1]) { // same diagonal, top-left to bottom-right
            int offset = 1;
            if (row < kPos[0]) { // above left
                while (row + offset <= kPos[0] && col + offset <= kPos[1]) {
                    if (board.getPieceAt(row + offset, col + offset) != null) {
                        return board.getPieceAt(row + offset, col + offset).getCode().equals(this.color + "K");
                    }
                    offset++;
                }
            } else { // below right
                while (row - offset >= kPos[0] && col - offset >= kPos[1]) {
                    if (board.getPieceAt(row - offset, col - offset) != null) {
                        return board.getPieceAt(row - offset, col - offset).getCode().equals(this.color + "K");
                    }
                    offset++;
                }
            }
        } else if (row - kPos[0] == kPos[1] - col) { // the other diagonal, top-right to bottom-left
            int offset = 1;
            if (row < kPos[0]) { // above right
                while (row + offset <= kPos[0] && col - offset >= kPos[1]) {
                    if (board.getPieceAt(row + offset, col - offset) != null) {
                        return board.getPieceAt(row + offset, col - offset).getCode().equals(this.color + "K");
                    }
                    offset++;
                }
            } else { // below left
                while (row - offset >= kPos[0] && col + offset <= kPos[1]) {
                    if (board.getPieceAt(row - offset, col + offset) != null) {
                        return board.getPieceAt(row - offset, col + offset).getCode().equals(this.color + "K");
                    }
                    offset++;
                }
            }
        }
        return false;
    }
}