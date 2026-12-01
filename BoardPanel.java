// All of this code was made with the help of Claude as we havent learned javax.swing

import java.awt.*;
import javax.swing.*;

/**
 * render the game
 */
public class BoardPanel extends JPanel {
    private static final Color LIGHT = new Color(238, 238, 210);
    private static final Color DARK = new Color(118, 150, 86);

    public Board board = new Board();
    
    // the syntax for paintComponent and different Graphics methods were provided by Claude
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        int squareSize = Math.min(getWidth(), getHeight()) / 8;

        for (int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                Piece pieceOnCurrSquare = null;
                
                if((i + j) % 2 == 0){
                    g.setColor(LIGHT);
                }else{
                    g.setColor(DARK);
                }

                g.fillRect(j * squareSize, i * squareSize, squareSize, squareSize);
                
                pieceOnCurrSquare = board.getPieceAt(i, j);
                if(pieceOnCurrSquare != null){
                    g.setFont(new Font("segoe UI Symbol", Font.PLAIN, (int)(squareSize * .75)));
                    g.setColor(Color.BLACK);
                    g.drawString(board.getPieceUnicode("" + pieceOnCurrSquare.getColor() + pieceOnCurrSquare.getType()), (j * squareSize) + (int)(squareSize * 0.15), (i * squareSize)+(int)(squareSize * 0.8));
                }
            }
        }
    }
}