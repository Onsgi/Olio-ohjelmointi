package main;

public class App {
    
    public static void main(String[] args) {
        Home home = new Home();
        System.out.println(Home.possibleLutemons);
        Lutemon lutemon = home.createLutemon();
        System.out.println(lutemon);
    }

}
