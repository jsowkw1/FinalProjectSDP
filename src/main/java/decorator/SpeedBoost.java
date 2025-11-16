package decorator;

import model.Player;

public class SpeedBoost extends PlayerDecorator {

    public SpeedBoost(Player wrapped) {
        super(wrapped);
        int newSkill = Math.min(100, wrapped.getSkill() + 5);
        wrapped.setSkill(newSkill);
    }

    @Override
    public String getInfo() {
        return wrapped.getInfo() + " +SpeedBoost";
    }
}
