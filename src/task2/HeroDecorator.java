package task2;

public abstract class HeroDecorator implements Hero {
    protected final Hero hero;

    protected HeroDecorator(Hero hero) {
        this.hero = hero;
    }

    public String getDescription() { return hero.getDescription(); }
    public int getAttack() { return hero.getAttack(); }
    public int getDefense() { return hero.getDefense(); }
}