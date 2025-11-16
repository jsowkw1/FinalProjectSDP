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

        // Создаём игроков
        Player lewandowski = ff.createPlayer("Lewandowski", 78);
        Player ansar = ff.createPlayer("Ansar", 70);
        Player mbappe = ff.createPlayer("Mbappe", 72);
        Player miras = ff.createPlayer("Miras", 74);

        // Создаём команды через Builder
        Team barcelona = new TeamBuilder()
                .setName("Barcelona")
                .setCoach("Beknazar")
                .setBudget(1_000_000)
                .addPlayer(lewandowski)
                .addPlayer(ansar)
                .setStrategyName("Attacking")
                .build();

        Team realMadrid = new TeamBuilder()
                .setName("Real Madrid")
                .setCoach("Mukhammedzhan")
                .setBudget(900_000)
                .addPlayer(mbappe)
                .addPlayer(miras)
                .setStrategyName("Attacking")
                .build();

        // Назначаем стратегии
        system.applyStrategy(barcelona, new AttackingStrategy());
        system.applyStrategy(realMadrid, new DefensiveStrategy());

        // Усиливаем игрока через Decorator
        lewandowski = new StaminaBoost(lewandowski);
        barcelona.getPlayers().set(0, lewandowski);

        // Выводим информацию
        System.out.println(barcelona.summary());
        System.out.println(realMadrid.summary());

        // Играем матч
        system.playMatch(barcelona, realMadrid);

        system.printLeagueTable();
        system.printPlayerStats();
    }
}
