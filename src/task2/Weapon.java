package task2;

public class Weapon extends HeroDecorator {
    public Weapon(Hero hero) { super(hero); }

    @Override
    public String getDescription() { return super.getDescription() + " + зброя"; }

    @Override
    public int getAttack() { return super.getAttack() + 10; }
}