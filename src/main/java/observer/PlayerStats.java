package observer;

import java.util.HashMap;
import java.util.Map;

public class PlayerStats implements Observer {
    private final Map<String, Integer> goals = new HashMap<>();

    @Override
    public void update(String matchSummary) {
        System.out.println("[PlayerStats] received update: " + matchSummary);
    }

    public void printStats() {
        System.out.println("Player stats (demo):");
        goals.forEach((k,v)-> System.out.println(k + ": " + v));
    }
}
