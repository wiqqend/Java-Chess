import java.io.*;
import java.util.*;

/**
 * handle user stats
 */
public class UserStats {
    
    /**
     * a format to store stats in
     */
    public static class Record{
        private final String id;
        private final String name;
        private int wins;
        private int games;

        /**
         * create a new record
         * @param id the record id
         * @param name the record name
         */
        private Record(String id, String name) {
            this.id = id;
            this.name = name;
        }
        /**
         * see the record's id
         * @return the id
         */
        public String getId(){
            return id;
        }
        /**
         * see the record's name
         * @return the name
         */
        public String getName(){
            return name;
        }
        /**
         * get the number of wins
         * @return wins
         */
        public int getWins(){
            return wins;
        }
        /**
         * get the number of games
         * @return games
         */
        public int getGames(){
            return games;
        }
        /**
         * get the winrate of the player
         * @return winrate
         */
        public double getWinRate(){
            if (games == 0){
                return 0;
            }
            else{
                return 100.0 * wins / games;
            }
        }
        @Override
        public String toString(){
            return id + "," + name + "," + wins + "," + games + "," + getWinRate() + "%";
        }
    }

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
            if (r.id.equalsIgnoreCase(id.trim())){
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
            winner.wins++;
            winner.games++;
        }
        if (loser != null) {
            loser.games++;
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
            p1.games++;
        }
        if (p2 != null) {
            p2.games++;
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
                    r.wins = Integer.parseInt(parts[2]);
                    r.games = Integer.parseInt(parts[3]);
                    records.add(r);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading user stats: " + e.getMessage());
        }

    }
    /**
     * save the stats to a file!
     * @return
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
