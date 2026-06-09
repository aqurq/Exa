package bl;

import beans.Drink;
import beans.Food;
import beans.Product;
import io.FileAccess;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MenuManager {

    private List<Product> allProducts;
    private List<Product> shownProducts;

    public List<Product> getShownProducts() {
        return shownProducts;
    }

    public void init() throws IOException {
        FileAccess f = new FileAccess();
        allProducts = FileAccess.getAllProducts();
        shownProducts = new ArrayList<>(allProducts);
    }

    public void filterByType(String type) {

        shownProducts = new ArrayList<>();

        if (type.equalsIgnoreCase("all"))
            shownProducts = new ArrayList<>(allProducts);
        if (type.equalsIgnoreCase("Food")) {
            for (int i = 0; i < allProducts.size(); i++) {
                if (allProducts.get(i) instanceof Food)
                    shownProducts.add(allProducts.get(i));
            }
        }
        if (type.equalsIgnoreCase("Drink")) {
            for (int i = 0; i < allProducts.size(); i++) {
                if (allProducts.get(i) instanceof Drink)
                    shownProducts.add(allProducts.get(i));
            }

        }


    }
    public void sortByType () {
        Collections.sort(shownProducts);
    }

    public void sortByPrice()
    {
        SortByPriceHelper helper = new SortByPriceHelper();
        shownProducts.sort(helper);
    }
    public void exportProducts(String filename) throws IOException {
        FileAccess.saveProducts(shownProducts, filename);
    }
}