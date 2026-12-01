import javax.swing.JFrame;

public class ChessWindow extends JFrame {

    public ChessWindow() {
        super("Chess");
        setSize(800, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new BoardPanel());
    }
}