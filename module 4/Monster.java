package main;

import java.io.Serializable;

public class Monster implements Serializable {
    String type;
    int health;

    public Monster(String newType, int newHealth) {
        type = newType;
        health = newHealth;
    }

    public void printInfo(int number) {
        String numStr = Integer.toString(number);
        String healthStr = Integer.toString(health);
        System.out.println(numStr + ": " + type + " / " + healthStr + "HP");
    }
    
    public boolean takeDamage(int dmg) {
        boolean dead = false;

        int remaining_health = health - dmg;
        health = remaining_health;
        if (remaining_health < 0) {
            remaining_health = 0;
        }
        String remainingHPStr = Integer.toString(remaining_health);
        if (remaining_health == 0) {
            dead = true;
            System.out.println(type + " on kuollut!");
        } else {
            System.out.println("Hirviöllä on " + remainingHPStr + " elämää jäljellä.");
        }
        return dead;
    }

}
