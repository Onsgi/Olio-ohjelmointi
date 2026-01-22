package main;

public class App {
    public static void main(String[] args) {
        Animal AnimalClassObject = new Animal("korkki", "Hevonen", 9);
        System.out.println(AnimalClassObject.name);
        System.out.println(AnimalClassObject.species);
        System.out.println(AnimalClassObject.age);
    }
}
