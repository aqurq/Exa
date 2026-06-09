package beans;

public class Drink extends Product {

    private boolean withAlcohol;
    private double liters;

    public Drink(String values) {
        super(values);
        String[] tokens = values.split(";");
        this.withAlcohol = Boolean.parseBoolean(tokens[4]);
        this.liters = Double.parseDouble(tokens[5]);
    }


    public String toCSV() {
        return "Drink;" + this.getName() + ";" + this.getDescription() + ";"
                + this.getPrice() + ";" + withAlcohol + ";" + this.liters + ";";
    }

    @Override
    public String toString() {
        return "[DRINK] " + this.getName() + " - " + this.getDescription()
                + " | €" + this.getPrice() + " | " + liters + "L | "
                + (withAlcohol ? "alcoholic" : "non-alcoholic");
    }
}