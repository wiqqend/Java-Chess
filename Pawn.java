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

        if(newRow >= 0 && newRow <= 8 && board.getPieceAt(newRow, col) == null){
            moves.add(new int[]{newRow, col});
            if(!hasMoved()){
                newRow += direction;
                moves.add(new int[]{newRow, col});
            }
        }
        
        return moves;
    }
    @Override 
    public List<int[]> getAttacks(Board board, int row, int col) {
        List<int[]> attacks = new ArrayList<>();

        return attacks;
    }
}
