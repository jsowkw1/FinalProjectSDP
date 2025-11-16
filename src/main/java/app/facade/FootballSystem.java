package app.facade;

import builder.TeamBuilder;
import decorator.SpeedBoost;
import factory.*;
import model.Player;
import model.Team;
import observer.LeagueTable;
import observer.Match;
import observer.PlayerStats;
import strategy.Strategy;

import java.util.ArrayList;
import java.util.List;

public class FootballSystem {
    private final LeagueTable leagueTable = new LeagueTable();
    private final PlayerStats playerStats = new PlayerStats();
    private final List<Team> teams = new ArrayList<>();

    public Team createTeam(String name, String coach, int budget) {
        TeamBuilder tb = new TeamBuilder();
        Team t = tb.setName(name).setCoach(coach).setBudget(budget).build();
        teams.add(t);
        return t;
    }

    public Player createPlayer(String role, String name, int skill) {
        PlayerFactory pf;
        switch (role.toLowerCase()) {
            case "forward": pf = new ForwardFactory(); break;
            case "midfielder": pf = new MidfielderFactory(); break;
            case "defender": pf = new DefenderFactory(); break;
            case "goalkeeper": pf = new GoalkeeperFactory(); break;
            default: pf = new MidfielderFactory(); break;
        }
        return pf.createPlayer(name, skill);
    }

    public Player applySpeedBoost(Player p) {
        return new SpeedBoost(p);
    }

    public void applyStrategy(Team t, Strategy strategy) {
        strategy.apply(t);
    }

    public void playMatch(Team home, Team away) {
        Match m = new Match(home, away);
        m.registerObserver(leagueTable);
        m.registerObserver(playerStats);
        m.play();
        System.out.println(m.getSummary());
    }

    public void printLeagueTable() {
        leagueTable.printTable();
    }

    public void printPlayerStats() {
        playerStats.printStats();
    }

    public List<Team> getTeams() { return teams; }
}
