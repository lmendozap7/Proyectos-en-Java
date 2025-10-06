package pkgGameClass;

import java.io.Serializable;

public class RankingScore implements Serializable {

    private static final long serialVersionUID = 1L;

    int count_players;
    private final List<Player> players;

    public RankingScore() {
        super();
        count_players = 5; // cantidad de record de puntuacion a salvar
        players = new List<Player>();
        players.AddRange(new Player[]{new Player("Alex", 4550, 4, 50),
            new Player("Artur", 648, 2, 32),
            new Player("Hanni", 660, 2, 15),
            new Player("Michel", 5489, 5, 60),
            new Player("Yeny", 389, 1, 28)
        });
        SortRanking();
    }

    public void AddPlayerRanking(Player new_player) {

        players.AddItem(new_player);
        SortRanking();
    }

    public pkgGameClass.List<Player> getPlayers_Ranking() {
        return players;
    }

    @Override
    public String toString() {
        SortRanking();
        String msg = "Players Ranking:\nName            Score       Del Lines       Level\n";

        if (players.IsEmpty()) {
            return msg + "There is not player's score in the list\n";
        }

        for (int i = 0; i < players.getCount(); i++) {
            Player p = players.getItem(i);
            msg += p.getName() + "          " + p.getScore() + "        " + p.getDel_lines() + "        " + p.getLevel() + "\n";
        }

        return msg;
    }

    public boolean IsNewRecord(int score) {

        if (players.getCount() < count_players) {
            return true;
        }

        for (int i = 0; i < players.getCount(); i++) {
            if (players.getItem(i).getScore() < score) {
                return true;
            }
        }
        return false;
    }

    public void SortRanking() {

        if (players.getCount() < 2) {
            return;
        }

        for (int i = 0; i < players.getCount() - 1; i++) {
            for (int j = i + 1; j < players.getCount(); j++) {
                if (players.getItem(j).getScore() > players.getItem(i).getScore()) {
                    players.SwapItems(i, j);
                }
            }
        }

        if (players.getCount() > count_players) {
            for (int i = count_players; i < players.getCount(); i++) {
                players.Remove(count_players);
            }
        }
    }
}
