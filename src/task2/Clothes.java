package task2;

public class Clothes extends HeroDecorator {
    public Clothes(Hero hero) { super(hero); }

    @Override
    public String getDescription() { return super.getDescription() + " + одяг"; }

    @Override
    public int getDefense() { return super.getDefense() + 5; }
}