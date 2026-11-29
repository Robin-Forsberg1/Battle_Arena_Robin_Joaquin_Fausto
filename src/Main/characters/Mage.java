package Main.characters;

public class Mage extends Fighter {

    public Mage() {
        FighterStats stats = FighterStats.MAGE;
        super(stats.getRole(), stats.getMaxHP(), stats.getMinDamage(), stats.getMaxDamage(),
                stats.getSpecialAction(), stats.getSpecialPoints());
    }

    @Override
    public String getRole() {return role;}

    @Override
    public String getSpecialAction() {return specialAction;}

    @Override
    public String specialAbility(Fighter target) {
        if (specialPoints < 0)
            throw new IllegalArgumentException(ErrorMessages.NO_NEGATIVE_HEALS.toString());
        int oldHp = hp;
        hp = Math.min(maxHp, hp + specialPoints);
        return "s "+ getRole()+" läker sig sljälv från " +
                oldHp + " HP till " + getHp() + " HP";
    }

}
