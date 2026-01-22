package main;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static ArrayList<Instrument> Instruments = new ArrayList<Instrument>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean exit = false;
        while (!exit) {
            System.out.println(
                "1) Lisää soitin\r\n" + 
                "2) Listaa soittimet\r\n" + 
                "3) Viritä kielisoittimet\r\n" + 
                "4) Soita rumpuja\r\n" + 
                "0) Lopeta ohjelma");

            String stringchoice = sc.nextLine();
            int intChoise = Integer.parseInt(stringchoice);
            
            switch (intChoise) {
                case 1:
                    System.out.println("Minkä soittimen haluat lisätä? 1) Kitara, 2) Viulu, 3) Rummut");
                    String instrumentChoiceStr = sc.nextLine();
                    int instrumentChoiceInt = Integer.parseInt(instrumentChoiceStr);

                    System.out.println("Anna valmistajan nimi:");
                    String manufacturer = sc.nextLine();
                    System.out.println("Anna hinta euroina:");
                    String priceStr = sc.nextLine();
                    int priceInt = Integer.parseInt(priceStr);

                    
                    Instrument newInstrument;
                    switch (instrumentChoiceInt) {
                        case 1:
                            newInstrument = new Guitar(manufacturer, priceInt);
                            Instruments.add(newInstrument);
                            System.out.println("Soitin lisätty listaan!");
                            break;
                        case 2:
                            newInstrument = new Violin(manufacturer, priceInt);
                            Instruments.add(newInstrument);
                            System.out.println("Soitin lisätty listaan!");
                            break;
                        case 3:
                            newInstrument = new Drum(manufacturer, priceInt);
                            Instruments.add(newInstrument);
                            System.out.println("Soitin lisätty listaan!");
                            break;
                        default:
                            System.out.println("Virheellinen soitinvalinta.");
                            break;
                    }

                    break;
                case 2:
                    if (Instruments.size() < 1) {
                        System.out.println("Ei lisättyjä soittimia.");
                        break;
                    } 
                    for (Instrument instrument : Instruments) {
                        String detailStr = instrument.getDetails();
                        System.out.println(detailStr);
                    }
                    break;
                case 3:
                    for (Instrument instrument : Instruments) {
                        if (instrument instanceof StringInstrument) {
                            StringInstrument stringInstrument = (StringInstrument)instrument;
                            stringInstrument.tune();
                        }
                    }
                    break;
                case 4:
                    for (Instrument instrument : Instruments) {
                        if (instrument instanceof Drum) {
                            Drum drum = (Drum)instrument;
                            drum.playBeat();
                        }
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
