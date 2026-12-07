/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.
Jacob Hartzell, 12/7
Naphtali Rutzky, 12/7
Eva Pathak, 12/7
Chandler Thompson, 12/7
*/
import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece {
    public Queen(char color) {
        super(color);
    }
    @Override
    public char getType() {
        return 'Q';
    }
    @Override
    public List<int[]> getMoves(Board board, int row, int col, boolean ignorePin) {
        List<int[]> moves = new ArrayList<>();
        addMoves(board, row, col, NESW, true, moves, ignorePin);
        addMoves(board, row, col, DIAG, true, moves, ignorePin);
        return moves;
    }

    @Override
    public boolean isPinned (int row, int col, int[] kPos, int[] dir, Board board) { // copies relevant sections from Bishop and Rook
        if (canBePinned(row, col, kPos, board)) {
            if (col == kPos[1] && dir[1] != 0) {// same column and not moving up/down
                if (row < kPos[0]) { // above
                    for (int i = row - 1; i >= 0; i--) { // not null && not same color && a rook or queen
                        Piece p = board.getPieceAt(i, col);
                        if (p != null) {
                            return p.getColor() != this.getColor() && (p instanceof Rook || p instanceof Queen);
                        }
                    }
                } else { // can't be equal, below
                    for (int i = row + 1; i < 8; i++) {
                        Piece p = board.getPieceAt(i, col);
                        if (p != null) {
                            return p.getColor() != this.getColor() && (p instanceof Rook || p instanceof Queen);
                        }
                    }
                }
            } else if (row == kPos[0] && dir[0] != 0) { // same row and not moving left/right
                if (col < kPos[1]) { // left
                    for (int i = col - 1; i >= 0; i--) { // not null && not same color && a rook or queen
                        Piece p = board.getPieceAt(row, i);
                        if (p != null) {
                            return p.getColor() != this.getColor() && (p instanceof Rook || p instanceof Queen);
                        }
                    }
                } else { // can't be equal, right
                    for (int i = col + 1; i < 8; i++) {
                        Piece p = board.getPieceAt(row, i);
                        if (p != null) {
                            return p.getColor() != this.getColor() && (p instanceof Rook || p instanceof Queen);
                        }
                    }
                }
            } else if (row - kPos[0] == col - kPos[1] && dir[0] != dir[1]) { // same diagonal, top-left to bottom-right
                int offset = 1;
                if (col < kPos[1]) { // above-left
                    while (row - offset >= 0 && col - offset >= 0) {
                        Piece p = board.getPieceAt(row - offset, col - offset);
                        if (p != null) {
                            return p.getColor() != this.getColor() && (p instanceof Bishop || p instanceof Queen);
                        }
                        offset++;
                    }
                } else { // below-right
                    while (row + offset < 8 && col + offset < 8) {
                        Piece p = board.getPieceAt(row + offset, col + offset);
                        if (p != null) {
                            return p.getColor() != this.getColor() && (p instanceof Bishop || p instanceof Queen);
                        }
                        offset++;
                    }
                } 
            } else if (row - kPos[0] == kPos[1] - col && dir[0] + dir[1] != 0) { // same diag, top-right to bottom-left
                int offset = 1;
                if (col < kPos[1]) { // below-left
                    while (row + offset < 8 && col - offset >= 0) {
                        Piece p = board.getPieceAt(row + offset, col - offset);
                        if (p != null) {
                            return p.getColor() != this.getColor() && (p instanceof Bishop || p instanceof Queen);
                        }
                        offset++;
                    }
                } else { // above-right
                    while (row - offset >= 0 && col + offset < 8) {
                        Piece p = board.getPieceAt(row - offset, col + offset);
                        if (p != null) {
                            return p.getColor() != this.getColor() && (p instanceof Bishop || p instanceof Queen);
                        }
                        offset++;
                    }
                }
            }
        }
        return false;
    }
    
}