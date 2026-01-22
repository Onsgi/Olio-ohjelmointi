package main;

import java.io.Serializable;
import java.util.ArrayList;

public class Cave implements Serializable {
    public ArrayList<Monster> monsterList = new ArrayList<Monster>();
    Player player;

    public Cave(Player NewPlayer) {
        player = NewPlayer;
    }

    public void addMonster(Monster monster) {
        monsterList.add(monster);
    }

    public void listMonsters() {
        if (monsterList.size() < 1) {
            System.out.println("Luola on tyhjä.");
        } else {
            int i = 1;
            for (Monster monster : monsterList) {
                monster.printInfo(i);
                i++;
            }
        }
    }
}
