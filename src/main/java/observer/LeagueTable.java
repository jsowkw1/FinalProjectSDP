package observer;

import java.util.HashMap;
import java.util.Map;

public class LeagueTable implements Observer {

    private final Map<String, int[]> table = new HashMap<>();

    @Override
    public void update(String matchSummary) {
        try {
            String s = matchSummary.replace("Match: ", "");
            String[] parts = s.split(" ");
            String homeName = parts[0];
            int homeGoals = Integer.parseInt(parts[1]);
            int awayGoals = Integer.parseInt(parts[3]);
            String awayName = parts[4];

            ensure(homeName);
            ensure(awayName);

            int[] h = table.get(homeName);
            int[] a = table.get(awayName);

            h[0]++; a[0]++;

            if (homeGoals > awayGoals) {
                h[1]++; a[3]++; h[4] += 3;
            } else if (homeGoals < awayGoals) {
                a[1]++; h[3]++; a[4] += 3;
            } else {
                h[2]++; a[2]++; h[4]++; a[4]++;
            }

        } catch (Exception ignored) {}
    }

    private void ensure(String name) {
        table.computeIfAbsent(name, k -> new int[5]);
    }

    public void printTable() {
        System.out.println("League Table:");
        table.forEach((k, v) ->
                System.out.printf("%s - P:%d W:%d D:%d L:%d Pts:%d%n",
                        k, v[0], v[1], v[2], v[3], v[4]));
    }
}
