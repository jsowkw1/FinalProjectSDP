package factory;

import model.Player;
import model.PlayerImpl;

public class GoalkeeperFactory implements PlayerFactory {
    @Override
    public Player createPlayer(String name, int skill) {
        return new PlayerImpl(name, "Goalkeeper", Math.min(100, Math.max(0, skill + 4)));
    }
}
