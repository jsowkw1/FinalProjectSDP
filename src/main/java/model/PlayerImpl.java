package model;

public class PlayerImpl implements Player {
    private final String name;
    private final String position;
    private int skill;

    public PlayerImpl(String name, String position, int skill) {
        this.name = name;
        this.position = position;
        this.skill = skill;
    }

    @Override
    public String getName() { return name; }

    @Override
    public String getPosition() { return position; }

    @Override
    public int getSkill() { return skill; }

    @Override
    public void setSkill(int skill) { this.skill = skill; }

    @Override
    public String getInfo() {
        return String.format("%s (%s) - skill: %d", name, position, skill);
    }
}
