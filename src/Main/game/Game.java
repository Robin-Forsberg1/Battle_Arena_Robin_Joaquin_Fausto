package Main.game;

import java.time.LocalDateTime;
import java.util.*;

public class Game {

    public List<Player> players = new ArrayList<>();
    String matchResult = TextList.MATCH_RESULT.toString();

    private Void collectInfo(String firstTarget, String addInfo){
        matchResult = matchResult.replaceFirst(firstTarget, addInfo);
        return null;
    }

    //Using TDD
    public void nameYourself(String name) {
        while (name == null || name.isBlank() || name.contains("re§") ||
                name.contains("d@te") || name.equals(TextList.CPU_NAME.toString())) {
            Scanner myName = new Scanner(System.in);
            System.out.print(TextList.INPUT_YOUR_NAME);
            name = myName.nextLine().trim();
        }
        players.add(new HumanPlayer(name));
        players.add(new ComputerPlayer(TextList.CPU_NAME.toString()));
        collectInfo("re§",name);
    }

    public void selectScreen(){
        System.out.println(TextList.CHOOSE_FIGHTER);
        for (Player player : players){ player.pickFighter();
            collectInfo("re§",player.getFighter().getName());}
        System.out.println();
    }

    public void battle() {

        double rounds = 0;
        Random random = new Random();
        if (random.nextBoolean()) Collections.reverse(players);

        System.out.println(TextList.FIGHT_STARTS+"\n"+
                players.get(0).getMyName() +TextList.PLAYERS_TURN);
        while (true) {
            System.out.println();
            players.get(0).selectMove(players.get(1).getFighter());
            players.get(1).printFightersHP(); rounds +=0.5d;
            if (players.get(1).getFightersHP() == 0) break;
            Collections.reverse(players);
        }
        collectInfo("re§",Math.round(rounds)+"");

        for (Player winner : players) {
            if (winner.getFightersHP() != 0){
                System.out.println(winner.getMyName() + TextList.WON+"\n");
                collectInfo("re§",winner.getMyName());}
        }
        collectInfo("d@te", LocalDateTime.now().toLocalDate().toString());
        System.out.println(matchResult); //Match result
    }
}
