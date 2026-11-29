package Main.game;

public enum TextList {
    INPUT_YOUR_NAME("OBS: Namn kan inte vara blanka/\"Datorn\"\n" +
            "eller innehålla: \"re§\", \"d@te\".\nVad är ditt namn?\nNamn: "),
    CHOOSE_FIGHTER("~~~~Välj en fighter~~~~"),
    FIGHT_STARTS("FIGHT BÖRJAS!\n"),
    PLAYERS_TURN(" börjar sin tur!\n"),
    WON(" är vinnaren!\n"),
    HUMAN_SELECT_MOVE("1: Attack | 2: PUT\nVälj nummer: "),
    UNKNOWN_MOVE("Okänd move...\n"),
    HUMAN_PICK_FIGHTER("1: Bågskytte | 2: Magiker | 3: Krigare\nVälj nummer: "),
    UNKNOWN_FIGHTER("Okänd fighter...\n"),
    MATCH_RESULT("~~~MATCH RESULTAT: d@te~~~\nSpelarens namn: re§\n" +
            "Spelarens fighter: re§\nDatorns fighter: re§\nAntal rundor: re§\nVinnare: re§\n");


    private final String sweText;
    TextList(String sweText) {this.sweText = sweText;}

    @Override
    public String toString() {return sweText;}

    public String putInBetween(String regex,String text) {
        return sweText.replaceAll(regex, text);}
}
