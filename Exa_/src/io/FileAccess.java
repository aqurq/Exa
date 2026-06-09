package io;

import beans.Drink;
import beans.Food;
import beans.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileAccess {

    public static List<Product> getAllProducts() throws IOException {
        List<Product> allProducts = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("res" + File.separator + "products.csv"));
        br.readLine();
        String line;
        while ((line = br.readLine()) != null) {
            String[] tokens = line.split(";");
            if (tokens[0].equals("Food")) {
                allProducts.add(new Food(line));
            } else {
                allProducts.add(new Drink(line));
            }
        }
        br.close();
        return allProducts;
    }

    public static void saveProducts(List<Product> products, String filename) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
        bw.write("type;name;description;price;withAlcohol;liters;sides");
        bw.newLine();
//        "type;name;description;price;withAlcohol;liters;sides"
        for (int i = 0; i < products.size(); i++) {
            bw.write(products.get(i).toCSV());
            bw.newLine();
        }
        bw.close();
    }
}