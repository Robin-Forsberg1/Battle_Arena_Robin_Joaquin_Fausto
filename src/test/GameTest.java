package test;

import main.game.*;
import org.junit.jupiter.api.*;
import java.time.Duration;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    Game game;
    Random random;

    @BeforeEach
    void setUp() {
        game = new Game();
        random = new Random();
    }

    //Using TDD
    @Test
    void nameYourselfGivesPlayerAName() {
        game.nameYourself("Fausto");
        assertEquals("Fausto", game.players.getFirst().getMyName());
    }

    //Using TDD, and got help with AI about greenlighting asserts
    @Test
    void nameYourselfCanNotGivePlayerAnyIllegalNames() {
        String[] illegalNames = {" ", "\n", "Datorn"};
        String illegalName = illegalNames[random.nextInt(0,illegalNames.length)];
        System.out.println("\n\nAnger fel namn: "+illegalName);
        assertThrows(Error.class, () ->
                assertTimeoutPreemptively(Duration.ofSeconds(1), () ->
                        game.nameYourself(illegalName)));
    }

    //Using TDD
    @Test
    void nameYourselfCanNotGivePlayerNamesThatContainsIllegalText() {
        String[] illegalTexts = {"re§","d@te"};
        String nameWithIllegalText = "Fausto"+ illegalTexts[random.nextInt(0, illegalTexts.length)];
        System.out.println("\n\nAnger namn med olagligt text: "+ nameWithIllegalText);
        assertThrows(Error.class, () ->
                assertTimeoutPreemptively(Duration.ofSeconds(1), () ->
                        game.nameYourself(nameWithIllegalText)));
    }
}