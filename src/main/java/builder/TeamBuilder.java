package builder;

import model.Player;
import model.Team;
import java.util.ArrayList;
import java.util.List;

public class TeamBuilder {
    private String name;
    private String coach;
    private int budget;
    private final List<Player> players = new ArrayList<>();
    private String strategyName = "Default";

    public TeamBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public TeamBuilder setCoach(String coach) {
        this.coach = coach;
        return this;
    }

    public TeamBuilder setBudget(int budget) {
        this.budget = budget;
        return this;
    }

    public TeamBuilder addPlayer(Player player) {
        this.players.add(player);
        return this;
    }

    public TeamBuilder setStrategyName(String strategyName) {
        this.strategyName = strategyName;
        return this;
    }

    public Team build() {
        Team team = new Team();
        team.setName(name);
        team.setCoach(coach);
        team.setBudget(budget);
        team.setStrategyName(strategyName);
        for (Player p : players) {
            team.addPlayer(p);
        }
        return team;
    }
}
