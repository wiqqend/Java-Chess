import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.BorderLayout;

// Makes the game window
import javax.swing.JLabel;
/**
 * The game window
 */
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
        
        // login
        UserStats stats = new UserStats("UserStats.txt");
        Record white = PlayerLogin.askForPlayer(null, stats, "White", null);
        if (white == null) System.exit(0);
        Record black = PlayerLogin.askForPlayer(null, stats, "Black", white);
        if (black == null) System.exit(0);

        BoardPanel panel = new BoardPanel();
        panel.setStats(stats, white, black);
        add(panel); 

        JLabel nameLabel = new JLabel(panel.getPlayersText());
        add(nameLabel, BorderLayout.NORTH);

        // TEMPORARY test button, delete when the sidebar exists
        JButton testButton = new JButton("Change Players");
        testButton.addActionListener(e -> {
            panel.changePlayers();
            nameLabel.setText(panel.getPlayersText()); // refresh the names
        });
        add(testButton, BorderLayout.SOUTH);
    }
}