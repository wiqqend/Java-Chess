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
        return null;
    }
    @Override 
    public List<int[]> getAttacks(Board board, int row, int col) {
        return null;
    } 
    
}
