package app;

import app.facade.FootballSystem;
import builder.TeamBuilder;
import decorator.StaminaBoost;
import factory.ForwardFactory;
import model.Player;
import model.Team;
import strategy.AttackingStrategy;
import strategy.DefensiveStrategy;

public class Main {
    public static void main(String[] args) {

        FootballSystem system = new FootballSystem();
        ForwardFactory ff = new ForwardFactory();

        // BEKNAZAR
        Player lewandowski = ff.createPlayer("Lewandowski", 78);
        Player ansar = ff.createPlayer("Ansar", 70);

        Team barcelona = new TeamBuilder()
                .setName("Barcelona")
                .setCoach("Beknazar")
                .setBudget(1_000_000)
                .addPlayer(lewandowski)
                .addPlayer(ansar)
                .setStrategyName("Attacking")
                .build();

        //  MUKHAMMEDZHAN
        Player mbappe = ff.createPlayer("Mbappe", 72);
        Player miras = ff.createPlayer("Miras", 74);

        Team realMadrid = new TeamBuilder()
                .setName("Real Madrid")
                .setCoach("Mukhammedzhan")
                .setBudget(900_000)
                .addPlayer(mbappe)
                .addPlayer(miras)
                .setStrategyName("Attacking")
                .build();

        // Beknazar
        system.applyStrategy(barcelona, new AttackingStrategy());
        // Mukhammedzhan
        system.applyStrategy(realMadrid, new DefensiveStrategy());

        // Beknazar
        lewandowski = new StaminaBoost(lewandowski);
        barcelona.getPlayers().set(0, lewandowski);

        System.out.println(barcelona.summary());
        System.out.println(realMadrid.summary());

        system.playMatch(barcelona, realMadrid);

        system.printLeagueTable();
        system.printPlayerStats();
    }
}
