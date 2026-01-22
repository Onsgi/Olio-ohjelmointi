package main;

public class Instrument {
    String manufacturer;
    int price;
    
    
    public Instrument(String manufacturer, int price) {
        this.manufacturer = manufacturer;
        this.price = price;
    }
    public String getDetails() {
        String detailStr = "Valmistaja: " + manufacturer + ", Hinta: " + price + "e";
        return detailStr;
    }
}
