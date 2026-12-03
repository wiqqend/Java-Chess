// All of this code was made with the help of Claude as we havent learned javax.swing

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;


/**
 * render the game
 */
public class BoardPanel extends JPanel {
    private static final Color LIGHT = new Color(238, 238, 210);
    private static final Color DARK = new Color(118, 150, 86);
    private static final Color SELECTED_HIGHLIGHT = new Color(246, 246, 105, 160);
    private static final Color MOVE_HINT = new Color(0, 0, 0, 45);

    private int selectedRow = -1;
    private int selectedCol = -1;

    private List<int[]> legalMoves = new ArrayList<>();

    public Board board = new Board();

    // runnable made with Claude
    private Runnable onMove = () -> {};

    public void setOnMove(Runnable onMove){
        this.onMove = onMove;
    }

    // constructor creating Mouse listener made with the help of Claude
    public BoardPanel() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }
        });
    }

    // Following methods made through the advice and assitance of Claude
    private void select(int row, int col){
        selectedRow = row;
        selectedCol = col;
        legalMoves = board.getPieceAt(row, col).getMoves(board, row, col);
    }

    private void clearSelection(){
        selectedRow = -1;
        selectedCol = -1;
        legalMoves = new ArrayList<>();
    }

    // confirm that a square is one of the selected pieces possible destinations
    private boolean isLegalMove(int row, int col){
        for(int[] move : legalMoves){
            if(move[0] == row && move[1] == col){
                return true;
            }
        }
        return false;
    }

    // Handles the user mouse click
    private void handleClick(int x, int y){
        int squareSize = Math.min(getWidth(), getHeight()) / 8;
        
        
        if(squareSize == 0){
            return;
        }

        int col = x / squareSize;
        int row = y / squareSize;
        
        if (row < 0 || row > 7 || col < 0 || col > 7){
            return;
        }

        Piece clicked = board.getPieceAt(row, col);

        if (selectedRow == -1){
            if(clicked != null && clicked.isWhite() == board.isWhiteTurn()){
                select(row, col);
            }
        }else{
            Piece selected = board.getPieceAt(selectedRow, selectedCol);

            boolean sameSquare = (row == selectedRow && col == selectedCol);
            boolean ownPiece = (clicked != null && clicked.getColor() == selected.getColor());

            if(sameSquare){
                clearSelection();
            }else if(ownPiece){
                select(row, col);
            }else{
                int fromRow = selectedRow;
                int fromCol = selectedCol;
                clearSelection();
                
                if(board.makeMove(fromRow, fromCol, row, col, ' ')){
                    onMove.run();
                }
            }
        }
        repaint();
    }
    
    // the syntax for paintComponent and different Graphics methods were provided by Claude
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // this is for the smooth circle look

        int squareSize = Math.min(getWidth(), getHeight()) / 8;

        for(int i = 0; i < 8; i++){
            for(int j = 0; j < 8; j++){
                Piece pieceOnCurrSquare = board.getPieceAt(i, j);
                
                int x = j * squareSize;
                int y = i * squareSize;

                // Draws the square
                if((i + j) % 2 == 0){
                    g2.setColor(LIGHT);
                }else{
                    g2.setColor(DARK);
                }
                g2.fillRect(x, y, squareSize, squareSize);

                // Yellow color for selected square
                if(i == selectedRow && j == selectedCol){
                    g2.setColor(SELECTED_HIGHLIGHT);
                    g2.fillRect(x, y, squareSize, squareSize);
                }

                // circles for where pieces can move
                if(isLegalMove(i, j)){
                    g2.setColor(MOVE_HINT);
                    if(pieceOnCurrSquare == null){
                        int dot = squareSize / 3;
                        g2.fillOval(x + (squareSize-dot) / 2, y + (squareSize - dot) / 2, dot, dot);         
                    }else{
                        // ring around the edge of a square for capture
                        int thickness = Math.max(2, squareSize / 10);
                        g2.setStroke(new BasicStroke(thickness));
                        g2.drawOval(x + thickness / 2, y + thickness / 2, squareSize - thickness, squareSize - thickness);

                    }
                }

                // Draw Piece
                if(pieceOnCurrSquare != null){
                    g2.setFont(new Font("segoe UI Symbol", Font.PLAIN, (int)(squareSize * .75)));
                    g2.setColor(Color.BLACK);
                    g2.drawString(board.getPieceUnicode("" + pieceOnCurrSquare.getColor() + pieceOnCurrSquare.getType()), x + (int)(squareSize * 0.15), y + (int)(squareSize * 0.8));
                }
            }
        }
    }
}