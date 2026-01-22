package main;

import java.io.Serializable;

public class Player implements Serializable {
    String name;
    Cave cave;

    public Player(String playerName) {
        name = playerName;
    }

    public void Cave(Cave NewCave) {
        cave = NewCave;
    }

    public void attack(Monster target) {
        System.out.println(name + " hyökkää " + target.type + " hirviöön!");
        boolean dead = target.takeDamage(10);
        if (dead) {
            cave.monsterList.remove(target);
        }
    }
}
