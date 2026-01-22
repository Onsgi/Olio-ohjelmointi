package main;

import java.util.ArrayList;

public class Factory {
    String name;
    ArrayList<Machine> machines = new ArrayList<Machine>();

    public Factory(String newName) {
        name = newName;
    }

    public void addMachine(Machine machine) {
        machines.add(machine);
    }

    public ArrayList<Machine> getMachines() {
        return machines;
    }

    public String getName() {
        return name;
    }

}
