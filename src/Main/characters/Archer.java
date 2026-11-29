package Main.characters;

public class Archer extends Fighter {

    public Archer() {
        FighterStats stats = FighterStats.ARCHER;
        super(stats.getRole(), stats.getMaxHP(), stats.getMinDamage(), stats.getMaxDamage(),
                stats.getSpecialAction(), stats.getSpecialPoints());
    }

    @Override
    public String getRole() {return role;}

    @Override
    public String getSpecialAction() {return specialAction;}

    @Override
    public String specialAbility(Fighter target) {
        int totalDamage = 0;
        for (int i = 0; i < specialPoints; i++) {
            totalDamage += attack(target);}
        return "s "+ getRole()+" attackerar "+ specialPoints +" gånger och gör totalt " +
                totalDamage + " skada på motståndarens "+target.getRole();
    }
}
