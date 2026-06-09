package ui;



import beans.Product;
import bl.MenuManager;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

    public class AutoMenuUI {
        private Scanner scanner;
        private MenuManager manager;

        public void init() throws IOException {
            scanner = new Scanner(System.in);
            manager = new MenuManager();
            manager.init();
        }

        public void showProducts() {
            List<Product> products = manager.getShownProducts();
            if (products.isEmpty()) {
                System.out.println("[!] No products to display.");
                return;
            }
            for (int i = 0; i < products.size(); i++) {
                System.out.println((i + 1) + ".) " + products.get(i));
            }
        }

        public void filterByTypeOfProduct() {
            String input;
            while (true) {
                System.out.print("Do you to want see food or drinks (food|drink|all): ");
                input = scanner.nextLine().toLowerCase();
                if (input.equals("food") || input.equals("drink") || input.equals("all")) break;
                System.out.println("[!] Invalid input. Please enter food, drink or all.");
            }
            manager.filterByType(input);
            System.out.println("Filtered Productions by: " + input);
        }

        public void sortByPrice() {
            manager.sortByPrice();
            System.out.println("Sorted Products by Price!");
        }

        public void sortByType() {
            manager.sortByType();
            System.out.println("Sorted Products by Type!");
        }

        public void exportProducts() throws IOException {
            System.out.print("Enter the filename: ");
            String filename = scanner.nextLine().trim();
            if (filename.isEmpty()) {
                System.out.println("[!] Filename cannot be empty.");
                return;
            }
            manager.exportProducts(filename);
            System.out.println("Successfully exported Data to " + filename);
        }

        public void run() throws IOException {
            init();
            boolean running = true;
            while (running) {
                System.out.println("\n-------------- Please Select An Option --------------");
                System.out.println("1.) Show Products");
                System.out.println("2.) Filter By Type of Product");
                System.out.println("3.) Sort By Price");
                System.out.println("4.) Sort By Type");
                System.out.println("5.) Export Data");
                System.out.println("6.) Exit");
                System.out.print("Your Choice: ");

                String input = scanner.nextLine().trim();
                switch (input) {
                    case "1": showProducts(); break;
                    case "2": filterByTypeOfProduct(); break;
                    case "3": sortByPrice(); break;
                    case "4": sortByType(); break;
                    case "5": exportProducts(); break;
                    case "6":
                        System.out.println("Thank you for using AutoMenu!");
                        running = false;
                        break;
                    default:
                        System.out.println("[!] Invalid choice. Please enter 1-6.");
                }
            }
            scanner.close();
        }

        public static void main(String[] args) throws IOException {
            new AutoMenuUI().run();
        }
    }

