//package main;
//
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.FileOutputStream;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.io.ObjectInputStream;
//import java.io.ObjectOutputStream;
//import java.util.ArrayList;
//
//public class Storage {
//
//    public void saveGame(String saveName, Cave cave) {
//        try {
//            FileOutputStream fileOutput = new FileOutputStream(saveName);
//            ObjectOutputStream fileWriter = new ObjectOutputStream(fileOutput);
//            fileWriter.writeObject(cave);
//            fileWriter.close();
//        } catch (IOException e) {
//            System.out.println("Rakettien tallentaminen ei onnistunut");
//            e.printStackTrace();
//        }
//
//    }
//}
//