package factory;

import model.Player;

public interface PlayerFactory {
    Player createPlayer(String name, int skill);
}
