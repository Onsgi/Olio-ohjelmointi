package main;

public class StringInstrument extends Instrument {
    int numberOfStrings;
    
    public StringInstrument(String manufacturer, int price, int nnumberOfStrings) {
        super(manufacturer, price);
        numberOfStrings = nnumberOfStrings;
    }
    public void tune() {
        System.out.println(manufacturer + " soittimesta viritettiin " + Integer.toString(numberOfStrings) + " kieltä!");
    }
}
