package Main.characters;

public class Warrior extends Fighter {

    public Warrior() {
        FighterStats stats = FighterStats.WARRIOR;
        super(stats.getRole(), stats.getMaxHP(), stats.getMinDamage(), stats.getMaxDamage(),
                stats.getSpecialAction(), stats.getSpecialPoints());
    }

    @Override
    public String getRole() {return role;}

    @Override
    public String getSpecialAction() {return specialAction;}

    @Override
    public String specialAbility(Fighter target) {
        defend();
        return "s "+ getRole()+" försvarar sig själv då nästa skada från motståndarens "
                + target.getRole()+" blir 1/"+specialPoints;
    }
}
