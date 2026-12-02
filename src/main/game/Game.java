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
            players.clear(); matchResult = TextList.MATCH_RESULT.toString();
            System.out.print(TextList.MENU);
            switch (scan.nextLine()) {
                case "1" -> {nameYourself(null); chooseFighter(); battle();}
                case "2" -> client.getMatchHistory();
                case "3" -> keepPlaying = false;
                default -> System.out.println(TextList.WRONG_INPUT);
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
    }

    private void battle() {

        double rounds = 0; Random shuffle = new Random();
        if (shuffle.nextBoolean()) Collections.reverse(players);

        System.out.println(TextList.FIGHT_STARTS+
                players.getFirst().getMyName()+TextList.PLAYERS_TURN);
        while (true) {
            players.getFirst().selectMove(players.getLast().getFighter());
            players.getLast().printFightersHP(); rounds +=0.5d;
            if (players.getLast().getFightersHP() == 0) break;
            Collections.reverse(players);
        }
        collectInfo("re§",Math.round(rounds)+"");
        System.out.println(players.getFirst().getMyName() + TextList.WON);
        collectInfo("re§",players.getFirst().getMyName());

        var dateTimePattern = DateTimeFormatter.ofPattern("yyyy-MM-dd | HH:mm");
        collectInfo("d@te", LocalDateTime.now().format(dateTimePattern));
        client.saveMatch(matchResult);
    }
}
