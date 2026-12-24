package task2;

public class Artifact extends HeroDecorator {
    public Artifact(Hero hero) { super(hero); }

    @Override
    public String getDescription() { return super.getDescription() + " + артефакт"; }

    @Override
    public int getAttack() { return super.getAttack() + 3; }

    @Override
    public int getDefense() { return super.getDefense() + 3; }
}