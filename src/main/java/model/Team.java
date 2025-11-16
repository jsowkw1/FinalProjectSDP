package model;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private String name;
    private String coach;
    private int budget;
    private final List<Player> players = new ArrayList<>();
    private String strategyName = "Default";

    public Team() {}

    // getters / setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCoach() { return coach; }
    public void setCoach(String coach) { this.coach = coach; }
    public int getBudget() { return budget; }
    public void setBudget(int budget) { this.budget = budget; }
    public List<Player> getPlayers() { return players; }
    public void addPlayer(Player p) { players.add(p); }
    public String getStrategyName() { return strategyName; }
    public void setStrategyName(String strategyName) { this.strategyName = strategyName; }

    public String summary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Team: ").append(name).append(", Coach: ").append(coach).append(", Budget: ").append(budget).append("\n");
        sb.append("Strategy: ").append(strategyName).append("\nPlayers:\n");
        for (Player p : players) sb.append(" - ").append(p.getInfo()).append("\n");
        return sb.toString();
    }
}
