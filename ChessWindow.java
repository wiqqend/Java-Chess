import javax.swing.JFrame;
import java.awt.BorderLayout;

// Makes the game window
public class ChessWindow extends JFrame {

    public ChessWindow() {
        super("Fake Chess.com");
        setSize(1050, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        BoardPanel boardPanel =  new BoardPanel();
        SidePanel sidePanel = new SidePanel();

        // refresh sidebar after every move
        boardPanel.setOnMove(() -> sidePanel.refresh(boardPanel.board));

        add(boardPanel, BorderLayout.CENTER);
        add(sidePanel, BorderLayout.EAST);
    }
}