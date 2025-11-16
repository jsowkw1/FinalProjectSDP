package strategy;

import model.Player;
import model.Team;

public class AttackingStrategy implements Strategy {
    @Override
    public void apply(Team team) {
        // naive example: slightly boost forwards' skill
        team.setStrategyName(name());
        for (Player p : team.getPlayers()) {
            if ("Forward".equalsIgnoreCase(p.getPosition())) {
                p.setSkill(Math.min(100, p.getSkill() + 3));
            }
        }
    }

    @Override
    public String name() { return "Attacking"; }
}
