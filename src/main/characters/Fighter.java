package main.characters;

import java.util.Random;

public abstract class Fighter implements Moves {
    protected final int maxHp,minDamage, maxDamage,specialPoints;
    protected final String role, specialAction;
    protected int hp;
    private boolean defending = false;
    private final Random random = new Random();

    public Fighter(FighterStats stats) {
        if (stats.getMaxHP() <= 0 || stats.getMinDamage() <= 0 ||
                stats.getMaxDamage() < stats.getMinDamage())
            throw new IllegalArgumentException(ErrorMessages.INVALID_STATS.toString());
        this.role = stats.getRole();
        this.maxHp = stats.getMaxHP();
        this.hp = stats.getMaxHP();
        this.minDamage = stats.getMinDamage();
        this.maxDamage = stats.getMaxDamage();
        this.specialAction = stats.getSpecialAction();
        this.specialPoints = stats.getSpecialPoints();
    }

    public int attack(Fighter target) {
        defending = false;
        int damage = random.nextInt(minDamage, maxDamage + 1);
        int actualDamage = target.takeDamage(damage);
        return actualDamage;
    }

    public int takeDamage(int damage) {
        if (damage < 0)
            throw new IllegalArgumentException(ErrorMessages.NO_NEGATIVE_DAMAGE.toString());
        if (defending) damage = Math.round((damage + 1) / specialPoints);
        int oldHp = hp;
        hp = Math.max(0, hp -damage);
        return oldHp - hp;
    }

    public int getHp(){return hp;}
    protected void defend() {defending = true;}
    public int getMaxHp() {return maxHp;}
    public abstract String getRole();
}