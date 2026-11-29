package Main.characters;

public enum FighterStats {
    ARCHER("Bågskytte",90,8,18,"Extra Attack",2),
    MAGE("Magiker",100,5,15,"Läka",10),
    WARRIOR("Krigare",110, 5, 15,"Försvar",2);

    private final String role,specialAction;
    private final int maxHp,minDamage,maxDamage, specialPoints;
    FighterStats(String role, int maxHp, int minDamage, int maxDamage,
                 String specialAction, int specialPoints) {
        this.role = role;
        this.maxHp = maxHp;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
        this.specialAction = specialAction;
        this.specialPoints = specialPoints;
    }
    public String getRole() {return role;}
    public int getMaxHP() {return maxHp;}
    public int getMinDamage() {return minDamage;}
    public int getMaxDamage() {return maxDamage;}
    public String getSpecialAction() {return specialAction;}
    public int getSpecialPoints() {return specialPoints;}
}
