package Test;

import Main.game.*;
import org.junit.jupiter.api.*;
import java.time.Duration;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    //Using TDD
    @Test
    void nameYourselfGivesPlayerAName() {
        game.nameYourself("Fausto");
        assertEquals("Fausto", game.players.get(0).getMyName());
    }

    //Using TDD, and got help with AI about greenlighting asserts
    @Test
    void nameYourselfCanNotGivePlayerAnyIllegalNames() {
        String[] illegalNames = {" ", "\n", "Datorn"};
        Random random = new Random();
        String illegalName = illegalNames[random.nextInt(0,illegalNames.length)];
        System.out.println("Fel namn: "+illegalName);
        assertThrows(Error.class, () ->
                assertTimeoutPreemptively(Duration.ofSeconds(1), () ->
                        game.nameYourself(illegalName)));
    }

    //Using TDD, and got help with AI about greenlighting asserts
    @Test
    void nameYourselfCanNotGivePlayerNamesThatContainsIllegalText() {
        String[] illegalTexts = {"re§","d@te"};
        Random random = new Random();
        String illegalText = illegalTexts[random.nextInt(0, illegalTexts.length)];
        System.out.println("Namn med ollaglig text: Fausto"+ illegalText);
        assertThrows(Error.class, () ->
                assertTimeoutPreemptively(Duration.ofSeconds(1), () ->
                        game.nameYourself(illegalText)));
    }
}