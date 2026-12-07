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
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
/**
 * The game window
 */
public class ChessWindow extends JFrame {

    /**
     * Build the game window. This asks both players to log in, then shows the board and the side panel and connects the side panel buttons to the board.
     */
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

        boardPanel.setStats(stats, white, black); 

        JLabel nameLabel = new JLabel(boardPanel.getPlayersText());
        add(nameLabel, BorderLayout.NORTH);

         // connect the sidebar buttons to the board
        sidePanel.setOnResign(color -> boardPanel.resign(color));
        sidePanel.setOnDraw(() -> boardPanel.offerDraw());
        sidePanel.setOnNewGame(() -> boardPanel.newGame());
        sidePanel.setOnChangePlayers(() -> {
            boardPanel.changePlayers();
            nameLabel.setText(boardPanel.getPlayersText()); // refresh the names
        });
    }
}