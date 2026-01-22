package main;

public class Worker {
    String name;
    String role;

    public Worker(String newName, String newRole) {
        name = newName;
        role = newRole;
    }

    public String getWorkerName() {
        return name;
    }

    public String getWorkerRole() {
        return role;
    }
}
