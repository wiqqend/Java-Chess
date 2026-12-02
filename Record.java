public class Record{
        private final String id;
        private final String name;
        private int wins;
        private int games;

        /**
         * create a new record
         * @param id the record id
         * @param name the record name
         */
        public Record(String id, String name) {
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
        public void addGame(){
            games++;
        }
        public void addWin(){
            wins++;
        }
        public void setWins(int wins){
            this.wins = wins;
        }
        public void setGames(int games){
            this.games = games;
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