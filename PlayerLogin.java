/*
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work.
Jacob Hartzell, 12/7
Naphtali Rutzky, 12/7
Eva Pathak, 12/7
Chandler Thompson, 12/7
*/
import java.awt.Component;
import javax.swing.JOptionPane;

// Login dialogs were written with Claude as we have not learned javax.swing
public class PlayerLogin {

    /**
     * Ask for one player's username, load or create their record
     * @param parent component the dialog centers on (null centers on screen)
     * @param stats the stats file handler
     * @param color "White" or "Black", shown in the prompt
     * @param other the other player's record, or null if not chosen yet
     * @return the record, or null if the user cancelled
     */
    public static Record askForPlayer(Component parent, UserStats stats, String color, Record other) {
        while (true) {
            // shows a text box, returns null if the user cancels
            String id = JOptionPane.showInputDialog(
                parent, "Enter username for " + color + ":", "Login", JOptionPane.QUESTION_MESSAGE);

            if (id == null) {
                return null;
            }
            id = id.trim();

            // reject bad names, then ask again
            if (id.isEmpty() || id.contains(",")) {
                JOptionPane.showMessageDialog(
                    parent, "The username cannot be empty or contain commas.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            // reject the same user on both sides
            if (other != null && other.getId().equalsIgnoreCase(id)) {
                JOptionPane.showMessageDialog(
                    parent, "That user is already playing the other color.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            // existing user, load it
            Record found = stats.find(id);
            if (found != null) {
                return found;
            }

            // new user, ask before creating
            int answer = JOptionPane.showConfirmDialog(
                parent, "No user named " + id + " exists. Create it?", "New user", JOptionPane.YES_NO_OPTION);
            if (answer == JOptionPane.YES_OPTION) {
                Record created = stats.create(id, id);
                stats.save(); // create() does not save by itself
                return created;
            }
            // if they pick No, the loop asks for a username again
        }
    }

    // Validates one name, then loads or creates its record
    // claude used to debug an error relaing to custom exceptions (forgot the method signature needs to say throws (error)), and relearn custom exceptions since I forgot how to do that
public static Record resolvePlayer(Component parent, UserStats stats, String id, Record other) throws InvalidPlayerInput {
    id = id.trim();
    if (id.isEmpty() || id.contains(",")) {
    throw new InvalidPlayerInput("The username cannot be empty or contain commas.");
}
if (other != null && other.getId().equalsIgnoreCase(id)) {
    throw new InvalidPlayerInput("That user is already playing the other color.");
}
    Record found = stats.find(id);
    if (found != null) {
        return found;
    }
    int answer = JOptionPane.showConfirmDialog(parent,
        "No user named " + id + " exists. Create it?", "New user", JOptionPane.YES_NO_OPTION);
    if (answer == JOptionPane.YES_OPTION) {
        Record created = stats.create(id, id);
        stats.save();
        return created;
    }
    return null;
}
}