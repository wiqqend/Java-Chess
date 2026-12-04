import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;


// for the chess.com looking sidebar / captures bar
public class SidePanel extends JPanel{
    private final JLabel blackCaptureLabel = new JLabel(" ");
    private final JLabel whiteCaptureLabel = new JLabel(" ");
    private final JLabel blackLeadLabel = new JLabel(" ");
    private final JLabel whiteLeadLabel = new JLabel(" ");

    private final DefaultTableModel moveModel = new DefaultTableModel(new String[]{"#", "White", "Black"}, 0){
        @Override
        public boolean isCellEditable(int row, int col){
            return false;
        }
    };

    private final JTable moveTable = new JTable(moveModel);

    public SidePanel(){
        setLayout(new BorderLayout(0, 8));
        setPreferredSize(new Dimension(240, 0));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setBackground(new Color(49, 46, 43));

        moveTable.setRowHeight(24);
        moveTable.setFillsViewportHeight(true);
        moveTable.setShowGrid(false);
        moveTable.setFont(new Font("SanSerif", Font.PLAIN, 14));
        moveTable.getColumnModel().getColumn(0).setMaxWidth(36);
        moveTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(moveTable);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(70, 67, 63)));

        add(buildCaptureRow("Black", blackCaptureLabel, blackLeadLabel), BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(buildCaptureRow("White", whiteCaptureLabel, whiteLeadLabel), BorderLayout.SOUTH);

    }

    // builds the capture row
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
    public void refresh(Board board){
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
    private int points(List<Piece> captured){
        int total = 0;
        for(Piece piece : captured){
            total += piece.getValue();
        }
        return total;
    }

    // conversion function made with the help of Claude
    private String piecesToString(List<Piece> captured, Board board){
        List<Piece> sorted = new ArrayList<>(captured);
        sorted.sort((a, b) -> b.getValue() - a.getValue());
        StringBuilder sb = new StringBuilder(" ");

        for(Piece piece : sorted){
            sb.append(board.getPieceUnicode(piece.getCode()));
        }

        return sb.toString();
    }

    // function to refresh the move tracker made with the help of Claude
    private void refreshMoves(List<String> history){
        moveModel.setRowCount(0);

        for(int i = 0; i < history.size(); i += 2){
            String white = history.get(i);
            String black = ((i + 1) < history.size()) ? history.get(i + 1) : "";
            moveModel.addRow(new Object[]{(i/2) + 1, white, black});
        }

        // keep the newest move viewable
        int last = moveModel.getRowCount() - 1;
        if(last >= 0){
            moveTable.scrollRectToVisible(moveTable.getCellRect(last, 0, true));
        }
    }
}
