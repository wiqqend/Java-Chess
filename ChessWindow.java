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

        add(new BoardPanel());
    }
}