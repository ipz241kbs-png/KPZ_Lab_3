package task2;

public class Main {
    public static void main(String[] args) {
        Hero warrior = new Weapon(new Weapon(new Clothes(new Warrior())));   // дві зброї
        Hero mage = new Artifact(new Artifact(new Clothes(new Mage())));     // два артефакти
        Hero palladin = new Artifact(new Weapon(new Clothes(new Palladin())));

        print(warrior);
        print(mage);
        print(palladin);
    }

    private static void print(Hero h) {
        System.out.println(h.getDescription()
                + " | атака: " + h.getAttack()
                + ", захист: " + h.getDefense());
    }
}