package main;

import java.util.ArrayList;

public class Safe {
    private String pinCode;
    private ArrayList<String> safeFolder = new ArrayList<String>();

    public Safe(String pinCode) {
        this.pinCode = pinCode;
    }

    public void setPin(String pinCode) {
        this.pinCode = pinCode;
    }

    public void addItem(String newInfo) {
        this.safeFolder.add(newInfo);
    }

    public ArrayList<String> getList(String pinTry) {    
        if (!(pinTry).equals(this.pinCode)) {
            System.out.println("Väärä PIN-koodi!");
        } else {
            return this.safeFolder;
        }
        return new ArrayList<String>();
    }
}

