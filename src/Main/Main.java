package Main;

import Main.game.Game;
import Server.Server;

public class Main {
    public static void main(String[] args) {

        //Server
        Thread serverThread = new Thread(new Server());
        serverThread.setDaemon(true);
        serverThread.start();

        //Game
        Game game = new Game();
        game.nameYourself(null);
        game.selectScreen();
        game.battle();
    }
}
