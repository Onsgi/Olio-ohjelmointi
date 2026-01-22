package main;

import java.util.ArrayList;
import java.util.Scanner;



public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Anna tehtaalle nimi:");
        String factoryName = sc.nextLine();
        Factory factory = new Factory(factoryName);

        boolean exit = false;
        while (!exit) {
            System.out.println(
                "1) Lisää kone\r\n" + 
                "2) Listaa kaikki koneet\r\n" + 
                "0) Lopeta ohjelma");

            String stringchoice = sc.nextLine();
            int intChoise = Integer.parseInt(stringchoice);
            
            switch (intChoise) {
                case 1:
                    System.out.println("Anna koneen tyyppi:");
                    String machineType = sc.nextLine();
                    System.out.println("Anna koneen malli:");
                    String machineModel = sc.nextLine();

                    System.out.println("Anna työntekijän nimi:");
                    String workerName = sc.nextLine();
                    System.out.println("Anna työntekijän ammattinimike:");
                    String workerRole = sc.nextLine();

                    Worker newWorker = new Worker(workerName, workerRole);

                    Machine newMachine = new Machine(machineType, machineModel, newWorker);
                    factory.addMachine(newMachine);

                    System.out.println("Kone lisätty!");

                    break;
                case 2:

                    String thefactoryName = factory.getName();
                    System.out.println("Tehtaasta " + thefactoryName + " löytyy seuraavat koneet:");
                    ArrayList<Machine> machineList = factory.getMachines();
                    for (Machine machine : machineList) {
                        machine.getMachineDetails();
                        System.out.println("");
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
