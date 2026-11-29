package main;

import main.game.Game;
import server.Server;

public class Main {
    public static void main(String[] args) {

        //Server
        Thread serverThread = new Thread(new Server());
        serverThread.setDaemon(true);
        serverThread.start();

        //Game
        Game game = new Game();
        game.menu();
    }
}
