import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


// for the chess.com looking sidebar / captures bar
public class SidePanel {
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
        
    }


}
