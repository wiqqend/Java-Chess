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
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.util.function.Consumer;


// for the chess.com looking sidebar / captures bar
public class SidePanel extends JPanel{
    // chess.com-like colors
    private static final Color PANEL_BG = new Color(38, 36, 33);
    private static final Color ROW_LIGHT = new Color(43, 41, 38);
    private static final Color ROW_DARK = new Color(38, 36, 33);
    private static final Color NUMBER_BG = new Color(33, 31, 29);
    private static final Color NUMBER_FG = new Color(133, 131, 128);
    private static final Color MOVE_FG = new Color(190, 189, 187);
    private static final Color LAST_MOVE_BG = new Color(69, 67, 64);
    private static final Color LAST_MOVE_FG = Color.WHITE;
    private static final Font MOVE_FONT = new Font("SansSerif", Font.BOLD, 14);

    private final JLabel blackCaptureLabel = new JLabel(" ");
    private final JLabel whiteCaptureLabel = new JLabel(" ");
    private final JLabel blackLeadLabel = new JLabel(" ");
    private final JLabel whiteLeadLabel = new JLabel(" ");

    private final DefaultTableModel moveModel = new DefaultTableModel(new String[]{"#", "White", "Black"}, 0){
        /**
         * Move table cells cannot be edited.
         *
         * @param row the row of the cell
         * @param col the column of the cell
         * @return always false
         */
        @Override
        public boolean isCellEditable(int row, int col){
            return false;
        }
    };

    private final JTable moveTable = new JTable(moveModel);

    // which cell holds the newest move, so it can be highlighted
    private int lastMoveRow = -1;
    private int lastMoveCol = -1;
    private Board board; //allows renderer to use getPieceUnicode
    // what the buttons do, the window fills these in with the setters below
    private Consumer<Character> onResign = color -> {}; // 'w' or 'b'
    private Runnable onDraw = () -> {};
    private Runnable onNewGame = () -> {};
    private Runnable onChangePlayers = () -> {};

    /**
     * Set what happens when a Resign button is clicked.
     *
     * @param onResign gets 'w' when white's button is clicked and 'b' when black's button is clicked
     */
    public void setOnResign(Consumer<Character> onResign){
        this.onResign = onResign;
    }

    /**
     * Set what happens when the Draw button is clicked.
     *
     * @param onDraw the code to run
     */
    public void setOnDraw(Runnable onDraw){
        this.onDraw = onDraw;
    }

    /**
     * Set what happens when the New Game button is clicked.
     *
     * @param onNewGame the code to run
     */
    public void setOnNewGame(Runnable onNewGame){
        this.onNewGame = onNewGame;
    }

    /**
     * Set what happens when the Players button is clicked.
     *
     * @param onChangePlayers the code to run
     */
    public void setOnChangePlayers(Runnable onChangePlayers){
        this.onChangePlayers = onChangePlayers;
    }

    /**
     * Build the side panel. It has the capture rows, a Resign button for each side, the Draw, New Game and Players buttons, and the move table.
     */
    public SidePanel(){
        setLayout(new BorderLayout(0, 8));
        setPreferredSize(new Dimension(240, 0));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setBackground(new Color(49, 46, 43));

        // move table styled like chess.com
        moveTable.setTableHeader(null);
        moveTable.setRowHeight(30);
        moveTable.setShowGrid(false);
        moveTable.setIntercellSpacing(new Dimension(0, 0));
        moveTable.setFillsViewportHeight(true);
        moveTable.setBackground(PANEL_BG);
        moveTable.setRowSelectionAllowed(false);
        moveTable.setFocusable(false);
        moveTable.setDefaultRenderer(Object.class, new MoveCellRenderer());
        moveTable.getColumnModel().getColumn(0).setMaxWidth(42);
        moveTable.getColumnModel().getColumn(0).setMinWidth(42);

        JScrollPane scroll = new JScrollPane(moveTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(70, 67, 63)));
        scroll.getViewport().setBackground(PANEL_BG);

        JButton blackResign = makeButton("Resign");
        blackResign.addActionListener(e -> onResign.accept('b'));
        JButton whiteResign = makeButton("Resign");
        whiteResign.addActionListener(e -> onResign.accept('w'));

        JButton drawButton = makeButton("Draw");
        drawButton.addActionListener(e -> onDraw.run());
        JButton newGameButton = makeButton("New Game");
        newGameButton.addActionListener(e -> onNewGame.run());
        JButton playersButton = makeButton("Players");
        playersButton.addActionListener(e -> onChangePlayers.run());

        JPanel controls = new JPanel(new GridLayout(1, 3, 3, 0));
        controls.setOpaque(false);
        controls.add(drawButton);
        controls.add(newGameButton);
        controls.add(playersButton);

        JPanel topArea = new JPanel(new BorderLayout(0, 4));
        topArea.setOpaque(false);
        topArea.add(buildCaptureRow("Black", blackCaptureLabel, blackLeadLabel), BorderLayout.CENTER);
        topArea.add(blackResign, BorderLayout.SOUTH);

        JPanel bottomArea = new JPanel(new BorderLayout(0, 4));
        bottomArea.setOpaque(false);
        bottomArea.add(controls, BorderLayout.NORTH);
        bottomArea.add(buildCaptureRow("White", whiteCaptureLabel, whiteLeadLabel), BorderLayout.CENTER);
        bottomArea.add(whiteResign, BorderLayout.SOUTH);

        add(topArea, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(bottomArea, BorderLayout.SOUTH);
    }
    /**
     * Make a small button with the style used by every button in the panel.
     *
     * @param text the label of the button
     * @return the new button
     */
    private JButton makeButton(String text){
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 11));
        button.setMargin(new Insets(2, 0, 2, 0));
        button.setFocusable(false);
        return button;
    }

    // draws each cell of the move table made with the help of Claude
    private class MoveCellRenderer extends DefaultTableCellRenderer{
        /**
         * Style one cell of the move table. Column 0 holds the move number, the other columns hold moves, and the newest move is highlighted.
         *
         * @param table the move table
         * @param value the value of the cell
         * @param isSelected not used, cells are never selected
         * @param hasFocus not used
         * @param row the row of the cell
         * @param col the column of the cell
         * @return the component that draws the cell
         */
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col){
            super.getTableCellRendererComponent(table, value, false, false, row, col);
            setFont(MOVE_FONT);

            if(col == 0){
                // move number column
                setText(value + ".");
                setBackground(NUMBER_BG);
                setForeground(NUMBER_FG);
                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(BorderFactory.createEmptyBorder());
            }else{
                setText(figurine(value == null ? "" : value.toString()));
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 6));

                if(row == lastMoveRow && col == lastMoveCol){
                    setBackground(LAST_MOVE_BG);
                    setForeground(LAST_MOVE_FG);
                }else{
                    setBackground(row % 2 == 0 ? ROW_LIGHT : ROW_DARK);
                    setForeground(MOVE_FG);
                }
            }
            return this;
        }
    }

 
    // swaps the piece letter for a chess piece symbol
    /**
     * Swap the piece letter at the start of a move for a chess symbol. Pawn moves have no letter, so they are returned as they are.
     *
     * @param move the move text, like Nf3
     * @return the move text with a symbol in place of the letter
     */
    private String figurine(String move){
        if(move.isEmpty() || board == null || "KQRBN".indexOf(move.charAt(0)) == -1){
            return move; // pawn moves like e4 have no piece letter
        }
        // "b" + letter gives the filled symbol, which is easier to read on the dark background
        return board.getPieceUnicode("b" + move.charAt(0)) + move.substring(1);
    }

    // builds the capture row
    /**
     * Build the row that shows a player's name, captured pieces and point lead.
     *
     * @param name the name shown for the row, like Black or White
     * @param captures the label that shows the captured pieces
     * @param lead the label that shows the point lead
     * @return the finished row
     */
    private JPanel buildCaptureRow(String name, JLabel captures, JLabel lead){
        JPanel row = new JPanel(new BorderLayout(6, 0));
        row.setOpaque(false);

        JLabel title = new JLabel(name);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 14));

        captures.setForeground(Color.WHITE);
        captures.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));

        lead.setForeground(new Color(190, 190, 190));
        lead.setFont(new Font("SansSerif", Font.BOLD, 14));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(title, BorderLayout.WEST);
        top.add(lead, BorderLayout.EAST);

        row.add(top, BorderLayout.NORTH);
        row.add(captures, BorderLayout.CENTER);
        row.setPreferredSize(new Dimension(0, 60));
        return row;
    }

    // rebuild the board state made with the help of Claude
    /**
     * Update the whole panel from the board. This redraws the captured pieces, the point lead and the move list.
     *
     * @param board the current board
     */
    public void refresh(Board board){
        this.board = board;

        List<Piece> byWhite = board.getCapturedPieces(true);
        List<Piece> byBlack = board.getCapturedPieces(false);

        blackCaptureLabel.setText(piecesToString(byBlack, board));
        whiteCaptureLabel.setText(piecesToString(byWhite, board));

        int diff = points(byWhite) - points(byBlack);
        whiteLeadLabel.setText(diff > 0 ? ("+" + diff) : " ");
        blackLeadLabel.setText(diff < 0 ? ("+" + (-diff)) : " ");

        refreshMoves(board.getMoveHistory());
    }

    // function to tally points
    /**
     * Add up the point values of a list of pieces.
     *
     * @param captured the pieces to add up
     * @return the total points
     */
    private int points(List<Piece> captured){
        int total = 0;
        for(Piece piece : captured){
            total += piece.getValue();
        }
        return total;
    }

    // conversion function made with the help of Claude
    /**
     * Turn a list of captured pieces into a string of symbols, with the highest value pieces first.
     *
     * @param captured the captured pieces
     * @param board the board, used to look up the symbols
     * @return the string of symbols
     */
    private String piecesToString(List<Piece> captured, Board board){
        List<Piece> sorted = new ArrayList<>(captured);
        // Piece implements Comparable, so this uses Piece.compareTo (lowest value first); reverseOrder flips it to highest first
        Collections.sort(sorted, Collections.reverseOrder());
        StringBuilder sb = new StringBuilder(" ");

        for(Piece piece : sorted){
            sb.append(board.getPieceUnicode(piece.getCode()));
        }

        return sb.toString();
    }

    // function to refresh the move tracker made with the help of Claude
    /**
     * Rebuild the move table from the move history and highlight the newest move.
     *
     * @param history the moves in the order they were played
     */
    private void refreshMoves(List<String> history){
        moveModel.setRowCount(0);

        for(int i = 0; i < history.size(); i += 2){
            String white = history.get(i);
            String black = ((i + 1) < history.size()) ? history.get(i + 1) : "";
            moveModel.addRow(new Object[]{(i/2) + 1, white, black});
        }

        // the newest move is the last entry: even index = white's column, odd index = black's column
        if(history.isEmpty()){
            lastMoveRow = -1;
            lastMoveCol = -1;
        }else{
            int lastIndex = history.size() - 1;
            lastMoveRow = lastIndex / 2;
            lastMoveCol = 1 + (lastIndex % 2);
        }

        // keep the newest move viewable
        int last = moveModel.getRowCount() - 1;
        if(last >= 0){
            moveTable.scrollRectToVisible(moveTable.getCellRect(last, 0, true));
        }
    }
}