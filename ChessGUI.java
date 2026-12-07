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
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Main class
 */
public class ChessGUI extends JFrame {
    /**
     * Start the program. This opens the chess window on the Swing thread.
     *
     * @param args command line arguments, not used
     */
    public static void main(String args[]){
        SwingUtilities.invokeLater(() -> {
            ChessWindow window = new ChessWindow();
            window.setVisible(true);
        });
    }
}
