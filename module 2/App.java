package main;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Anna auton merkki: ");
        String brandString = sc.nextLine();
        System.out.print("Anna auton malli: ");
        String modelString = sc.nextLine();

        Car carClassObject = new Car(brandString, modelString);
        
        boolean exit = false;
        while (!exit) {
            System.out.println("1) Näytä auton tila\n2) Muokkaa auton merkkiä ja mallia\n3) Kiihdytä autoa\n4) Hidasta autoa\n0) Lopeta ohjelma");
            String stringchoice = sc.nextLine();
            int intChoise = Integer.parseInt(stringchoice);
            
            switch (intChoise) {
                case 1:
                    System.out.println("Auto: " + carClassObject.brand + " " + carClassObject.model + ", Nopeus: " + carClassObject.speed + " km/h");
                    break;
                case 2:
                    System.out.print("Anna uusi auton merkki: ");
                    String newBrand = sc.nextLine();
                    carClassObject.brand = newBrand;
                    System.out.print("Anna uusi auton malli: ");
                    String newModel = sc.nextLine();
                    carClassObject.model = newModel;
                    break;
                case 3:
                    System.out.print("Kuinka monta km/h haluat kiihdyttää? ");
                    String stringSpeedIncrease = sc.nextLine();
                    accelerate(carClassObject, stringSpeedIncrease);
                    break;
                case 4:
                    System.out.print("Kuinka monta km/h haluat hidastaa? ");
                    String stringSpeedDecrease = sc.nextLine();
                    deaccelerate(carClassObject, stringSpeedDecrease);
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

    static void accelerate(Car carClassObject, String stringSpeedIncrease) {
        
        int intSpeedIncrease = Integer.parseInt(stringSpeedIncrease);
        if (intSpeedIncrease < 0) {
            System.out.println("Nopeuden täytyy olla positiivinen luku.");
        } else {
            carClassObject.speed = carClassObject.speed + intSpeedIncrease;
        }
    }

    static void deaccelerate(Car carClassObject, String stringSpeedDecrease) {
        int intSpeedDecrease = Integer.parseInt(stringSpeedDecrease);

        if (intSpeedDecrease < 0) {
            System.out.println("Nopeuden täytyy olla positiivinen luku.");
        } else {
            carClassObject.speed = carClassObject.speed - intSpeedDecrease;
            if (carClassObject.speed < 0) {
                carClassObject.speed = 0;
            }
        }
    }
}
