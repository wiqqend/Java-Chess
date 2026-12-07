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
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * handle user stats
 */
public class UserStats{
    private final String fileName;
    private final List<Record> records = new ArrayList<>();
    /**
     * Create a new stats object
     * @param fileName the file to store stats in
     */
    public UserStats(String fileName){
        this.fileName = fileName;
        load();
    }
    /**
     * get the record you want :D
     * @param id record id
     * @return the record you want :D
     */
    public Record find(String id){
        for (Record r : records){
            if (r.getId().equalsIgnoreCase(id.trim())){
                return r;
            }
        }
        return null;
    }
    /**
     * create a new record + store it
     * @param id record id
     * @param name record name
     * @return the record
     */
    public Record create(String id, String name){
        name = name.trim();
        if (name.isEmpty()) {
            name = id;
        }
        Record r = new Record(id.trim(), name);
        records.add(r);
        return r;
    }
    /**
     * record the result of a won/lost game in the records
     * @param winner winner of the game
     * @param loser loser of the game
     * @return the success
     */
    public boolean recordWin(Record winner, Record loser){
        if (winner != null) {
            winner.addWin();
            winner.addGame();
        }
        if (loser != null) {
            loser.addGame();
        }
        return save();
    }
    /**
     * record the result of a game that was drawn
     * @param p1 one of the players
     * @param p2 the other player
     * @return success
     */
    public boolean recordDraw(Record p1, Record p2){
        if (p1 != null) {
            p1.addGame();
        }
        if (p2 != null) {
            p2.addGame();
        }
        return save();
    }
    /**
     * load the stats from a file!
     */
    public void load(){
        File file = new File(fileName);
        if (!file.exists()){
            return;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    Record r = new Record(parts[0], parts[1]);
                    r.setWins(Integer.parseInt(parts[2]));
                    r.setGames(Integer.parseInt(parts[3]));
                    records.add(r);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading user stats: " + e.getMessage());
        }

    }
    /**
     * save the stats to a file!
     * @return true if the file was written without errors
     */
    public boolean save(){
        try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
            for (Record r : records) {
                out.println(r);
            }
        return !out.checkError();
        } catch (IOException e) {
            return false;
        }
    }
}
