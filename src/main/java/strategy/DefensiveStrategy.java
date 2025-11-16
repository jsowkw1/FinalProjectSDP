package strategy;

import model.Player;
import model.Team;

public class DefensiveStrategy implements Strategy {
    @Override
    public void apply(Team team) {
        team.setStrategyName(name());
        for (Player p : team.getPlayers()) {
            if ("Defender".equalsIgnoreCase(p.getPosition()) || "Goalkeeper".equalsIgnoreCase(p.getPosition())) {
                p.setSkill(Math.min(100, p.getSkill() + 3));
            }
        }
    }

    @Override
    public String name() { return "Defensive"; }
}
