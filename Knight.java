import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece{
    // create a constuctor, with a char parameter for the color of the piece

    public Knight(char color) {
        super(color);
    }
    // create a static final 2d int array of possible moves
    private static final int[][] MOVES = {
        {-2,-1}, {-2,1}, {-1,-2}, {-1,2}, {1,-2}, {1,2}, {2,-1}, {2,1}
    };
        
    
    // override gettype method to return 'N' for knight
    @Override 
    public char getType() {
        return 'N'
    }
    
    // override getMoves method to return a list(new arraylist) of possible moves for the knight
    @Override 
    public List<int[]> getMoves() {
        List<int[]> moves = new ArrayList<>();
        addMoves(moves, Moves);
        return moves;
    }
    // call addmoves
    
}
