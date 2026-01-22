package main;

public class Machine {
    String type;
    String model;
    Worker operator;

    public Machine(String machineType, String machineModel, Worker worker) {
        type = machineType;
        model = machineModel;
        operator = worker;
    }

    public String getMachineDetails() {
        System.out.println("Koneen tiedot: " + type + ", " + model);
        String workerName = operator.getWorkerName();
        String workerRole = operator.getWorkerRole();
        System.out.println("Työntekijän tiedot: " + workerName + ", " + workerRole);
        return "placeholder";
    }

}
