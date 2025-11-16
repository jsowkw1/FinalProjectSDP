package strategy;

import model.Team;

public interface Strategy {
    void apply(Team team);
    String name();
}
