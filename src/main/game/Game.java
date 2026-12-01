package main.game;

import server.Client;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Game {

    public List<Player> players = new ArrayList<>();
    private String matchResult = "";
    private Client client = new Client();
    private Scanner scan = new Scanner(System.in);

    private void collectInfo(String firstTarget, String addInfo){
        matchResult = matchResult.replaceFirst(firstTarget, addInfo);
    }

    public void menu(){
        boolean keepPlaying = true;
        System.out.println(TextList.GAME_TITLE);
        while (keepPlaying) {
            players.clear();
            matchResult = TextList.MATCH_RESULT.toString();
            System.out.print(TextList.MENU);
            switch (scan.nextLine()){
                case "1": nameYourself(null);
                chooseFighter(); battle(); break;
                case "2": client.getMatchHistory(); break;
                case "3": keepPlaying = false; break;
                default: System.out.println(TextList.WRONG_INPUT); break;
            }
        }
    }

    //Using TDD
    public void nameYourself(String name) {
        while (name == null || name.isBlank() || name.equals("Datorn") ||
                name.contains("re§") || name.contains("d@te")) {
            System.out.print(TextList.INPUT_YOUR_NAME);
            name = scan.nextLine().trim();
        }
        players.add(new HumanPlayer(name));
        players.add(new ComputerPlayer("Datorn"));
        collectInfo("re§",name);
    }

    private void chooseFighter(){
        System.out.println(TextList.CHOOSE_FIGHTER);
        for (Player player : players){ player.pickFighter();
            collectInfo("re§",player.getFighter().getRole());}
        System.out.println();
    }

    private void battle() {

        double rounds = 0;
        Random random = new Random();
        if (random.nextBoolean()) Collections.reverse(players);

        System.out.println(TextList.FIGHT_STARTS+
                players.get(0).getMyName() +TextList.PLAYERS_TURN);
        while (true) {
            players.get(0).selectMove(players.get(1).getFighter());
            players.get(1).printFightersHP(); rounds +=0.5d;
            if (players.get(1).getFightersHP() == 0) break;
            Collections.reverse(players);
        }
        collectInfo("re§",Math.round(rounds)+"");

        for (Player winner : players) {
            if (winner.getFightersHP() != 0){
                System.out.println(winner.getMyName() + TextList.WON);
                collectInfo("re§",winner.getMyName());}
        }
        var dateTimePattern = DateTimeFormatter.ofPattern("yyyy-MM-dd | HH:mm");
        collectInfo("d@te", LocalDateTime.now().format(dateTimePattern));
        client.saveMatch(matchResult);
    }
}
