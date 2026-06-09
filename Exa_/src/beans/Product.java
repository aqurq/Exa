package beans;

public class Product implements Comparable <Product>{
    private String name;
    private String description;
    private double price;

    public Product (String values) {
        String[] tokens;

        tokens = values.split(";");
        this.name = tokens[1];
        this.description = tokens[2];
        this.price = Double.parseDouble(tokens[3]);
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public String toCSV() {
        return this.name + ";" + this.description + ";" + this.price;
    }


    @Override
    public int compareTo(Product o) {
        if (this instanceof Drink && o instanceof Drink)
            return 0;
        if (this instanceof Drink && o instanceof Food)
            return -1;
        if (this instanceof Food && o instanceof Drink)
            return 1;
        if (this instanceof Food && o instanceof Food)
            return 0;
        else return 0;
    }

}
