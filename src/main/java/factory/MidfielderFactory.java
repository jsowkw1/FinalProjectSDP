package factory;

import model.Player;
import model.PlayerImpl;

public class MidfielderFactory implements PlayerFactory {
    @Override
    public Player createPlayer(String name, int skill) {
        return new PlayerImpl(name, "Midfielder", Math.min(100, Math.max(0, skill)));
    }
}
