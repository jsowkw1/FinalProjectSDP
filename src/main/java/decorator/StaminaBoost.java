package decorator;

import model.Player;

public class StaminaBoost extends PlayerDecorator {

    public StaminaBoost(Player wrapped) {
        super(wrapped);
        int newSkill = Math.min(100, wrapped.getSkill() + 4);
        wrapped.setSkill(newSkill);
    }

    @Override
    public String getInfo() {
        return wrapped.getInfo() + " +StaminaBoost";
    }
}
