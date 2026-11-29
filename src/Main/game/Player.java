package Main.game;

import Main.characters.*;

public abstract class Player implements Control {
    private String myName;
    private Fighter myFighter;

    protected Player(String myName) {this.myName = myName;}
    protected int getFightersHP() {return myFighter.getHp();}
    protected void printFightersHP () {
        System.out.println(getMyName() +"s " +
                myFighter.getRole()+ "ns HP: " + myFighter.getHp()+"\n");
    }

    protected Fighter getFighter() {return myFighter;}
    public String getMyName() {return myName;}

    protected boolean useMove(String choice, Fighter target){
        boolean moveFound = true;
        switch (choice){
            case "1":
                int damage = myFighter.attack(target);
                System.out.println(getMyName() +"s " +myFighter.getRole()+
                        " gör " + damage + " skada på motståndarens "+ target.getRole());
                break;
            case "2":
                System.out.println(getMyName() + myFighter.specialAbility(target));
                break;
            default: moveFound = false; break;
        } return moveFound;
    }

    protected Fighter fighterList(String choice){
        myFighter = switch (choice) {
            case "1" -> new Archer();
            case "2" -> new Mage();
            case "3" -> new Warrior();
            default -> null;
        }; return myFighter;
    }
}