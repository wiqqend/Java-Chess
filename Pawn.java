import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece {
    public Pawn(char color) { 
        super(color); 
    }

    @Override
    public char getType() {
        return 'P';
    }
    
    @Override 
    public List<int[]> getMoves(Board board, int row, int col, boolean ignorePin) {
        List<int[]> moves = new ArrayList<>();
        
        // get a direction based on white or black
        int direction = isWhite() ? -1 : 1;
        int newRow = row + direction;

        if(newRow >= 0 && newRow < 8 && board.getPieceAt(newRow, col) == null){
            if (!isPinned(row, col, board.getKPos(this), new int[]{direction, 0}, board) || ignorePin) {
                moves.add(new int[]{newRow, col});

                int twoAhead = newRow + direction;
                if(!hasMoved() && board.getPieceAt(twoAhead, col) == null){
                    moves.add(new int[]{twoAhead, col});
                }
            }
        }

        // offers capture if piece is top left
        if(newRow >= 0 && newRow < 8 && (col-1) >= 0 && (col-1) < 8 && (board.getPieceAt(newRow, (col-1)) != null && board.getPieceAt(newRow, (col-1)).getColor() != this.getColor())){
            if (!isPinned(row, col, board.getKPos(this), new int[]{direction, -1}, board) || ignorePin) moves.add(new int[]{newRow, (col-1)});
        }

        // offers capture if piece is top right
        if(newRow >= 0 && newRow < 8 && (col+1) >= 0 && (col+1) < 8 && (board.getPieceAt(newRow, (col+1)) != null && board.getPieceAt(newRow, (col+1)).getColor() != this.getColor())){
            if (!isPinned(row, col, board.getKPos(this), new int[]{direction, 1}, board) || ignorePin) moves.add(new int[]{newRow, (col+1)});
        }  
        // en passant
        for (int i = -1; i <= 1; i += 2) {
            int c = col + i;
            if (c >= 0 && c < 8 && board.isEnPassantTarget(newRow, c)) {
                Piece beside = board.getPieceAt(row, c);
                if (beside instanceof Pawn && beside.getColor() != getColor() && (!isPinned(row, col, board.getKPos(this), new int[]{direction, c - col}, board) || ignorePin)) {
                    moves.add(new int[]{newRow, c});
                }
            }
        }
        
        
        /*
    In Pawn.java

Remove the two handleEnPassantCapture calls from getMoves. This method only lists moves. Other code calls it to test moves, so it must not change the board.
Keep only one en passant check per side. Right now isEnPassantTarget and isEnPassantCapture both add the same move, so you get duplicates.
Make the pawn check that the capture is legal for its own color. A white pawn should not capture the square skipped by another white pawn. The target must belong to an enemy pawn's move.
Delete the big comment block. It is only noise now.
    }*/
        
        return moves;
    }

    @Override
    public boolean isPinned (int row, int col, int[] kPos, int[] dir, Board board) { // copies relevant sections from Bishop and Rook
        if (canBePinned(row, col, kPos, board)) {
            // pawns can move UP and DIAGONAL UP
            // or the other color is DOWN and DIAGONAL DOWN
            if (col == kPos[1] && dir[1] != 0) {// same column and NOT MOVING STRAIGHT UP/DOWN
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
            } else if (row == kPos[0]) { // same row, no need to check for dir bc pawns cannot move straight left/right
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
            } else if (row - kPos[0] == col - kPos[1] && dir[0] != dir[1]) { // same diagonal, top-left to bottom-right and not moving along it
                int offset = 1;
                if (col < kPos[1]) { // above-left
                    while (row - offset >= 0 && col - offset >= 0) {
                        Piece p = board.getPieceAt(row - offset, col - offset);
                        if (p != null) {
                            System.out.println("pawn sees " + p.getCode() + " " + dir[0] + " " + dir[1]);
                            return p.getColor() != this.getColor() && (p instanceof Bishop || p instanceof Queen);
                        }
                        offset++;
                    }
                } else { // below-right
                    while (row + offset < 8 && col + offset < 8) {
                        Piece p = board.getPieceAt(row + offset, col + offset);
                        if (p != null) {
                            System.out.println("pawn sees " + p.getCode() + " " + dir[0] + " " + dir[1]);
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
                            System.out.println("pawn sees " + p.getCode() + " " + dir[0] + " " + dir[1]);
                            return p.getColor() != this.getColor() && (p instanceof Bishop || p instanceof Queen);
                        }
                        offset++;
                    }
                } else { // above-right
                    while (row - offset >= 0 && col + offset < 8) {
                        Piece p = board.getPieceAt(row - offset, col + offset);
                        if (p != null) {
                            System.out.println("pawn sees " + p.getCode() + " " + dir[0] + " " + dir[1]);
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
