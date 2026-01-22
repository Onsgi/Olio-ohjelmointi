package main;

import java.util.ArrayList;
import java.util.Random;

public class Home {

    static ArrayList<String> possibleLutemons = new ArrayList<String>();
    static int idCounter = 0;

    public Home() {
        possibleLutemons.clear();

        possibleLutemons.add("black");
        possibleLutemons.add("white");
        possibleLutemons.add("orange");
        possibleLutemons.add("pink");
        possibleLutemons.add("green");

    }
    
    public Lutemon createLutemon() {
        
        int lutemonTotal = possibleLutemons.size();

        Random random = new Random();
        int randomInt = random.nextInt(lutemonTotal);
        Lutemon newLutemon;
        System.out.println(possibleLutemons.get(0) == "black");

        switch (possibleLutemons.get(randomInt)) {
            case "black":
                newLutemon = new Black();
                System.out.println("ss");
            case "white":
                newLutemon = new White();
            case "orange":
                newLutemon = new Orange();
            case "pink":
                newLutemon = new Pink();
            case "green":
                newLutemon = new Green();
            default:
                newLutemon = new Lutemon();
        }

        newLutemon.attack = random.nextInt(15) + 16;
        newLutemon.defense = random.nextInt(15) + 16;
        newLutemon.maxHealth = random.nextInt(15) + 16;
        newLutemon.experinence = 0;
        newLutemon.id = idCounter;
        idCounter += 1;
        newLutemon.health = newLutemon.maxHealth;
        newLutemon.status = "neutral";
        newLutemon.colour = possibleLutemons.get(randomInt);
        System.out.println(newLutemon);

        return newLutemon;
    }

}
