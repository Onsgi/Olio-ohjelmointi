package main;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;


public class App {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Syötä pelaajan nimi:");
        String player_name = sc.nextLine();
        //Player player = new Player(player_name);
        Cave cave = new Cave(new Player(player_name));
        //Storage storage = new Storage();
        Player player = cave.player;
        cave.player.Cave(cave);

        boolean exit = false;
        while (!exit) {
            System.out.println("1) Lisää luolaan hirviö\r\n" +
                "2) Listaa hirviöt\r\n" +
                "3) Hyökkää hirviöön\r\n" +
                "4) Tallenna peli\r\n" +
                "5) Lataa peli\r\n" +
                "0) Lopeta peli");

            String stringchoice = sc.nextLine();
            int intChoise = Integer.parseInt(stringchoice);
            
            switch (intChoise) {
                case 1:
                    System.out.println("Anna hirviön tyyppi:");
                    String type = sc.nextLine();
                    System.out.println("Anna hirviön elämän määrä numerona:");
                    String StringHealth = sc.nextLine();
                    int health = Integer.parseInt(StringHealth);
                    Monster monster = new Monster(type, health);
                    cave.addMonster(monster);
                    break;
                case 2:
                    if (cave.monsterList.size() < 1) {
                        System.out.println("Luola on tyhjä.");
                        break;
                    }
                    System.out.println("Luolan hirviöt:");
                    cave.listMonsters();
                    break;
                case 3:
                    if (cave.monsterList.size() < 1) {
                        System.out.println("Luola on tyhjä.");
                        break;
                    }
                    System.out.println("Valitse hirviö, johon hyökätä:");
                    cave.listMonsters();

                    String monsterStr = sc.nextLine();
                    int monsterNum = Integer.parseInt(monsterStr)-1;
                    Monster attackedMonster = cave.monsterList.get(monsterNum);
                    cave.player.attack(attackedMonster);
                    break;
                case 4:
                    System.out.println("Anna tiedoston nimi, johon peli tallentaa:");
                    String saveName = sc.nextLine();
                    try {
                        ObjectOutputStream rocketWriter = new ObjectOutputStream(new FileOutputStream(saveName));
                        rocketWriter.writeObject(cave);
                        rocketWriter.close();
                    } catch (IOException e) {
                        System.out.println("Rakettien tallentaminen ei onnistunut");
                        e.printStackTrace();
                    }
                    System.out.println("Peli tallennettiin tiedostoon " + saveName + ".");
                    break;
                case 5:
                    System.out.println("Anna tiedoston nimi, josta peli ladataan:");
                    String loadName = sc.nextLine();
                    try {
                        ObjectInputStream rocketReader = new ObjectInputStream(new FileInputStream(loadName));
                        cave = (Cave) rocketReader.readObject();
                        rocketReader.close();
                    } catch (FileNotFoundException e) {
                        System.out.println("Tiedoston lukeminen ei onnistunut");
                        e.printStackTrace();
                    } catch (IOException e) {
                        System.out.println("Tiedoston lukeminen ei onnistunut");
                        e.printStackTrace();
                    } catch (ClassNotFoundException e) {
                        System.out.println("Tiedoston lukeminen ei onnistunut");
                        e.printStackTrace();
                    }
                    System.out.println("Peli ladattu tiedostosta " + loadName + ". Tervetuloa takaisin, " + player.name + ".");
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("Syöte oli väärä");
                    break;
            }
        }

        sc.close();
        System.out.println("Peli päättyy. Kiitos pelaamisesta!");

    }
}
