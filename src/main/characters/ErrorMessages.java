package main.characters;

public enum ErrorMessages {
    INVALID_STATS("Ogiltiga karaktärsvärden"),
    NO_NEGATIVE_DAMAGE("Skada kan inte vara negativ"),
    NO_NEGATIVE_HEALS("Läkningen kan inte vara negativ");

    private final String sweText;
    ErrorMessages(String sweText) {this.sweText = sweText;}

    @Override
    public String toString() {return sweText;}
}
