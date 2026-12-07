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
    private UserStats stats;
    private Record whiteRecord;
    private Record blackRecord;

    private int selectedRow = -1;
    private int selectedCol = -1;

    private List<int[]> legalMoves = new ArrayList<>();

    public Board board = new Board();

    // runnable made with Claude
    private Runnable onMove = () -> {};

    private boolean gameOver = false;

    /**
     * Set what happens after a move is made, for example refreshing the side panel.
     *
     * @param onMove the code to run after each move
     */
    public void setOnMove(Runnable onMove){
        this.onMove = onMove;
    }

    // constructor creating Mouse listener made with the help of Claude
    /**
     * Create the board panel and listen for mouse clicks.
     */
    public BoardPanel() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }
        });
    }

    // Following methods made through the advice and assitance of Claude
    /**
     * Select the piece on a square and load its moves, so they can be shown.
     *
     * @param row the row of the piece
     * @param col the column of the piece
     */
    private void select(int row, int col){
        selectedRow = row;
        selectedCol = col;
        legalMoves = board.getPieceAt(row, col).getMoves(board, row, col, false);
    }

    /**
     * Clear the selected piece and its moves.
     */
    private void clearSelection(){
        selectedRow = -1;
        selectedCol = -1;
        legalMoves = new ArrayList<>();
    }


    // Made with Claude
    /**
     * Ask the player which piece a pawn should become.
     *
     * @return 'Q', 'R', 'B' or 'N', or a space if the dialog was closed
     */
    private char askPromotion(){
        String[] names = {"Queen", "Rook", "Bishop", "Knight"};
        char[] codes = {'Q', 'R', 'B', 'N'};

        int choice = JOptionPane.showOptionDialog(
            this, "Promote your pawn to:", "Pawn Promotion",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
            null, names, names[0]);

        if(choice < 0){
            return ' ';
        }
        return codes[choice];
    }


    // sets up win screen made with Claude
/**
 * Check for checkmate or stalemate after a move. If the game is over, this records the result in the stats file and shows the result screen.
 */
private void checkGameOver(){
    if(board.isCheckmate()){
        // the side to move is mated, so the side that just moved wins
        boolean whiteWon = !board.isWhiteTurn();
        Record winner = whiteWon ? whiteRecord : blackRecord;
        Record loser = whiteWon ? blackRecord : whiteRecord;
        gameOver = true;
        boolean saved = stats.recordWin(winner, loser);
        showResult("Checkmate! " + winner.getName() + " wins.", saved);
    }else if(board.isStalemate()){
        gameOver = true;
        boolean saved = stats.recordDraw(whiteRecord, blackRecord);
        showResult("Stalemate. The game is a draw.", saved);
    }
}

// the given side ('w' or 'b') resigns, even out of turn
/**
 * Make one side resign. This can be done at any time, even out of turn. After the player confirms, the other player wins and the result is saved and shown.
 *
 * @param color 'w' if white resigns, 'b' if black resigns
 */
public void resign(char color){
    if(gameOver){
        return;
    }
    boolean whiteResigns = (color == 'w');
    Record resigner = whiteResigns ? whiteRecord : blackRecord;
    Record winner = whiteResigns ? blackRecord : whiteRecord;

    int answer = JOptionPane.showConfirmDialog(
        this, resigner.getName() + " resigns?\n" + winner.getName() + " will win.",
        "Resign", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
    if(answer != JOptionPane.YES_OPTION){
        return;
    }

    gameOver = true;
    clearSelection();
    boolean saved = stats.recordWin(winner, resigner);
    showResult(winner.getName() + " wins by resignation.", saved);
    repaint();
}

/**
 * Offer a draw. A dialog asks if both players agree. If they do, the game ends in a draw and the result is saved and shown.
 */
public void offerDraw(){
    if(gameOver){
        return;
    }
    int answer = JOptionPane.showConfirmDialog(
        this, whiteRecord.getName() + " and " + blackRecord.getName() + ",\ndo you both agree to a draw?",
        "Draw Offer", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
    if(answer != JOptionPane.YES_OPTION){
        return;
    }
    gameOver = true;
    clearSelection();
    boolean saved = stats.recordDraw(whiteRecord, blackRecord);
    showResult("Draw by agreement.", saved);
    repaint();
}

// the win screen, shows the result and both players' updated stats
/**
 * Show the game over screen with the result and both players' updated stats.
 *
 * @param headline the first line of the message, such as who won
 * @param saved false if the stats file could not be saved, which adds a warning
 */
private void showResult(String headline, boolean saved){
    String message = headline + "\n\n" + statsLine(whiteRecord) + "\n" + statsLine(blackRecord);
    if(!saved){
        message += "\n\nWarning: the stats file could not be saved.";
    }
    JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
}

/**
 * Make one line of text with a player's name, wins, games and win rate.
 *
 * @param r the player's record
 * @return the text for the line
 */
private String statsLine(Record r){
    return String.format("%s: %d wins, %d games, %.1f%% win rate",
        r.getName(), r.getWins(), r.getGames(), r.getWinRate());
}

/**
 * Start a new game with the same players. This makes a fresh board, clears the selection and refreshes the side panel.
 */
public void newGame(){
    board = new Board();
    gameOver = false;
    clearSelection();
    onMove.run(); // refreshes the sidebar
    repaint();
}



    // confirm that a square is one of the selected pieces possible destinations
    /**
     * Check if a square is one of the selected piece's destinations.
     *
     * @param row the row of the square
     * @param col the column of the square
     * @return true if the selected piece can move there
     */
    private boolean isLegalMove(int row, int col){
        for(int[] move : legalMoves){
            if(move[0] == row && move[1] == col){
                return true;
            }
        }
        return false;
    }

    // Handles the user mouse click
    /**
     * Handle a mouse click on the board. A click can select a piece, change the selection, or move the selected piece. It asks for a promotion piece when needed and checks for game over after a move. Nothing happens once the game is over.
     *
     * @param x the x position of the click in pixels
     * @param y the y position of the click in pixels
     */
    private void handleClick(int x, int y){
        if (gameOver){
            return;
        }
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

                char promotion = ' ';
                boolean isPromotion = isLegalMove(row, col) && selected instanceof Pawn && (row == 0 || row == 7);

                if(isPromotion){
                    promotion = askPromotion();
                    if(promotion == ' '){
                        return;
                    }
                }

                clearSelection();
                
                if(board.makeMove(fromRow, fromCol, row, col, promotion, false)){
                onMove.run();
                repaint();      // show the final position before the dialog
                checkGameOver();
}
            }
        }
        repaint();
    }
    
    // the syntax for paintComponent and different Graphics methods were provided by Claude
    /**
     * Draw the board, the selection, the move hints and the pieces.
     *
     * @param g the graphics object to draw with
     */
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

    /**
     * Give the panel the stats file handler and the two players.
     *
     * @param stats the stats file handler
     * @param whiteRecord the record of the white player
     * @param blackRecord the record of the black player
     */
    public void setStats(UserStats stats, Record whiteRecord, Record blackRecord){
        this.stats = stats;
        this.whiteRecord = whiteRecord;
        this.blackRecord = blackRecord;
    }

// Dialog code written with the help of Claude as we have not learned javax.swing

// returns the names for the temporary label
/**
 * Get a line of text with both player names.
 *
 * @return the text, like White: name     Black: name
 */
public String getPlayersText() {
    return "White: " + whiteRecord.getName() + "     Black: " + blackRecord.getName();
}
/**
 * Show a dialog where both usernames can be typed over. Each name is checked, and a new name can be created. The players are only replaced if every name is valid. Cancelling or an invalid name changes nothing.
 */
public void changePlayers() {
    // text fields start with the current ids, so the user can type over them
    JTextField whiteField = new JTextField(whiteRecord.getId(), 15);
    JTextField blackField = new JTextField(blackRecord.getId(), 15);

    Object[] content = {
        new JLabel("Change Players"),
        "White:", whiteField,
        "Black:", blackField
    };

    int result = JOptionPane.showConfirmDialog(
        this, content, "Change Players",
        JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

    if (result != JOptionPane.OK_OPTION) {
        return; // cancelled, change nothing
    }

    String whiteId = whiteField.getText().trim();
    String blackId = blackField.getText().trim();

    // both fields must hold different names
    if (whiteId.equalsIgnoreCase(blackId)) {
        JOptionPane.showMessageDialog(this, "Both players cannot be the same user.",
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    Record newWhite;
    Record newBlack;
    // keep the current record if the name did not change
    try{
    newWhite = whiteId.equalsIgnoreCase(whiteRecord.getId())
        ? whiteRecord : PlayerLogin.resolvePlayer(this, stats, whiteId, null);
    if (newWhite == null) return;

    newBlack = blackId.equalsIgnoreCase(blackRecord.getId())
        ? blackRecord : PlayerLogin.resolvePlayer(this, stats, blackId, newWhite);
    if (newBlack == null) return;
    } catch (InvalidPlayerInput e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    // only replace the players once both names pass
    whiteRecord = newWhite;
    blackRecord = newBlack;
    repaint();
}
}