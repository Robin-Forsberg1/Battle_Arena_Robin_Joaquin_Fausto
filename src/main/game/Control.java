package main.game;

import main.characters.Fighter;

public interface Control {
    void selectMove(Fighter target);
    void pickFighter();
}
