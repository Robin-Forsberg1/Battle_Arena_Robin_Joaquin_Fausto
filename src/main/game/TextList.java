package main.game;

public enum TextList {
    GAME_TITLE("~~~BATTLE ARENA~~~\n"),
    MENU("Spela: 1\nMatchhistorik: 2\nAvsluta: 3\nVälj: "),
    INPUT_YOUR_NAME("\nOBS: Namn kan inte vara blanka/\"Datorn\"\n" +
            "eller innehålla: \"re§\", \"d@te\".\nVad är ditt namn?\nNamn: "),
    WRONG_INPUT("Fel input...\n"),
    CHOOSE_FIGHTER("\n~~~~Välj en fighter~~~~"),
    FIGHT_STARTS("FIGHT BÖRJAS!\n"),
    PLAYERS_TURN(" börjar sin tur!\n"),
    HUMAN_SELECT_MOVE("1: Attack | 2: PUT\nVälj nummer: "),
    HUMAN_PICK_FIGHTER("1: Bågskytte | 2: Magiker | 3: Krigare\nVälj nummer: "),
    WON(" är vinnaren!\n"),
    DATE_TIME("yyyy-MM-dd | HH:mm"),
    MATCH_RESULT("~~~RESULTAT d@te~~~\nSpelarens namn: re§\n" +
            "Spelarens fighter: re§\nDatorns fighter: re§\nAntal rundor: re§\nVinnare: re§\n");


    private final String sweText;
    TextList(String sweText) {this.sweText = sweText;}

    @Override
    public String toString() {return sweText;}

    public String putInBetween(String regex,String text) {
        return sweText.replaceAll(regex, text);}
}
