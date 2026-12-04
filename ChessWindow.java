import javax.swing.JFrame;

/**
 * The game window
 */
public class ChessWindow extends JFrame {

    public ChessWindow() {
        super("Fake Chess.com");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        UserStats stats = new UserStats("UserStats.txt");
        Record white = PlayerLogin.askForPlayer(null, stats, "White", null);
        if (white == null) System.exit(0);
        Record black = PlayerLogin.askForPlayer(null, stats, "Black", white);
        if (black == null) System.exit(0);
        
        add(new BoardPanel());
    }
}