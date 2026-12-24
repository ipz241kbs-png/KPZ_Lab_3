package task2;

record Warrior() implements Hero {
    public String getDescription() { return "Warrior"; }
    public int getAttack() { return 15; }
    public int getDefense() { return 10; }
}

record Mage() implements Hero {
    public String getDescription() { return "Mage"; }
    public int getAttack() { return 20; }
    public int getDefense() { return 4; }
}

record Palladin() implements Hero {
    public String getDescription() { return "Palladin"; }
    public int getAttack() { return 12; }
    public int getDefense() { return 15; }
}