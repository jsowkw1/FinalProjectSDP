package observer;

import model.Team;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Match implements Subject {
    private final Team home;
    private final Team away;
    private final List<Observer> observers = new ArrayList<>();
    private int homeGoals;
    private int awayGoals;

    public Match(Team home, Team away) {
        this.home = home;
        this.away = away;
    }

    @Override
    public void registerObserver(Observer o) { observers.add(o); }

    @Override
    public void removeObserver(Observer o) { observers.remove(o); }

    @Override
    public void notifyObservers() {
        String summary = getSummary();
        for (Observer o : observers) o.update(summary);
    }

    public void play() {
        // VERY simple deterministic-ish simulation using average skills
        int homeSkill = avgSkill(home);
        int awaySkill = avgSkill(away);
        Random r = new Random();
        // goals influenced by relative skill and chance
        homeGoals = Math.max(0, (homeSkill - awaySkill) / 10 + r.nextInt(3));
        awayGoals = Math.max(0, (awaySkill - homeSkill) / 10 + r.nextInt(3));
        // notify observers
        notifyObservers();
    }

    private int avgSkill(Team t) {
        return (int) t.getPlayers().stream().mapToInt(p -> p.getSkill()).average().orElse(50.0);
    }

    public String getSummary() {
        return String.format("Match: %s %d - %d %s (homeAvg=%d, awayAvg=%d)",
                home.getName(), homeGoals, awayGoals, away.getName(), avgSkill(home), avgSkill(away));
    }

    public int getHomeGoals() { return homeGoals; }
    public int getAwayGoals() { return awayGoals; }
    public Team getHome() { return home; }
    public Team getAway() { return away; }
}
