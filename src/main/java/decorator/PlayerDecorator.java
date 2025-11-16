package decorator;

import model.Player;

public abstract class PlayerDecorator implements Player {
    protected final Player wrapped;

    public PlayerDecorator(Player wrapped) {
        this.wrapped = wrapped;
    }

    @Override public String getName() { return wrapped.getName(); }
    @Override public String getPosition() { return wrapped.getPosition(); }
    @Override public int getSkill() { return wrapped.getSkill(); }
    @Override public void setSkill(int skill) { wrapped.setSkill(skill); }
    @Override public String getInfo() { return wrapped.getInfo(); }
}
