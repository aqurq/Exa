package beans;

public class Food extends Product {

    private String sides;

    public Food(String values) {
        super(values);
        String[] tokens = values.split(";");
        this.sides = tokens[6];
    }


    public String toCSV() {
        return "Food;" + this.getName() + ";" + this.getDescription() + ";"
                + this.getPrice() + ";;;" + this.sides + ";";
    }

    @Override
    public String toString() {
        return "[FOOD] " + this.getName() + " - " + this.getDescription()
                + " | €" + this.getPrice() + " | Sides: " + this.sides;
    }
}