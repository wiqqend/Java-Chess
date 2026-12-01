import java.util.List;
import java.util.ArrayList;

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
        
        return moves;
    }
}
