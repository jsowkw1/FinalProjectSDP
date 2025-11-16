package observer;

import java.util.HashMap;
import java.util.Map;

public class PlayerStats implements Observer {
    private final Map<String, Integer> goals = new HashMap<>(); // demo only by player name string

    @Override
    public void update(String matchSummary) {
        // In this simplified demo we don't simulate scorers; just log that match happened.
        // In extended version you can simulate scorers and increment goals map.
        // We'll just print received summary for demonstration.
        System.out.println("[PlayerStats] received update: " + matchSummary);
    }

    public void printStats() {
        System.out.println("Player stats (demo):");
        goals.forEach((k,v)-> System.out.println(k + ": " + v));
    }
}
