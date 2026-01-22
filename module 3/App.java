package main;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Safe safeClassObject = new Safe("0000");

        
        boolean exit = false;
        while (!exit) {
            System.out.println("1) Aseta PIN-koodi\r\n" + //
                                "2) Lisää tietoja kansioon\r\n" + //
                                "3) Listaa tiedot kansiosta\r\n" + //
                                "0) Lopeta ohjelma");
            String stringchoice = sc.nextLine();
            int intChoise = Integer.parseInt(stringchoice);
            
            switch (intChoise) {
                case 1:
                    System.out.println("Anna uusi PIN-koodi:");
                    String newPin = sc.nextLine();
                    safeClassObject.setPin(newPin);
                    break;
                case 2:
                    System.out.println("Anna kansioon lisättävä tieto:");
                    String newInfo = sc.nextLine();
                    safeClassObject.addItem(newInfo);
                    break;
                case 3:
                    System.out.println("Anna PIN-koodi:");
                    String pinTry = sc.nextLine();
                    ArrayList<String> safeFolder = safeClassObject.getList(pinTry);
                    for (String item : safeFolder) {
                        System.out.println(item);
                    }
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
        System.out.println("Kiitos ohjelman käytöstä.");

    }
}