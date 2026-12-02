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
    public List<int[]> getMoves(Board board, int row, int col) {
        List<int[]> moves = new ArrayList<>();
        
        // get a direction based on white or black
        int direction = isWhite() ? -1 : 1;
        int newRow = row + direction;

        if(newRow >= 0 && newRow < 8 && board.getPieceAt(newRow, col) == null){
            moves.add(new int[]{newRow, col});

            int twoAhead = newRow + direction;
            if(!hasMoved() && board.getPieceAt(twoAhead, col) == null){
                moves.add(new int[]{twoAhead, col});
            }
        }

        // offers capture if piece is top left
        if(newRow >= 0 && newRow < 8 && (col-1) >= 0 && (col-1) < 8 && (board.getPieceAt(newRow, (col-1)) != null && board.getPieceAt(newRow, (col-1)).getColor() != this.getColor())){
            moves.add(new int[]{newRow, (col-1)});
        }

        // offers capture if piece is top right
        if(newRow >= 0 && newRow < 8 && (col+1) >= 0 && (col+1) < 8 && (board.getPieceAt(newRow, (col+1)) != null && board.getPieceAt(newRow, (col+1)).getColor() != this.getColor())){
            moves.add(new int[]{newRow, (col+1)});
        }  
        if (board.isEnPassantTarget(newRow, (col-1))) {
            moves.add(new int[]{newRow, (col-1)});
        }
        if (board.isEnPassantTarget(newRow, (col+1))) {
            moves.add(new int[]{newRow, (col+1)});
        }
        if (board.getPieceAt(row, col).isWhite()){
            if (board.isEnPassantCapture(row, col-1, 'b')) {
                moves.add(new int[]{newRow, (col-1)});
            }
            if (board.isEnPassantCapture(row, col+1, 'b')) {
                moves.add(new int[]{newRow, (col+1)});
            }
        } else {
            if (board.isEnPassantCapture(row, col-1, 'w')) {
                moves.add(new int[]{newRow, (col-1)});
            }
            if (board.isEnPassantCapture(row, col+1, 'w')) {
                moves.add(new int[]{newRow, (col+1)});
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
}
