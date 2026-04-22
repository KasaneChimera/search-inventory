import com.pluralsight.Product;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Product> inventory = getInventory();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter product name to search: ");
        String searchTerm = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Product product : inventory) {
            if (product.getName().toLowerCase().contains(searchTerm)) {
                product.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No products found.");
        }

        scanner.close();
    }

    public static ArrayList<Product> getInventory() {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(1, "Laptop", 899.99));
        products.add(new Product(2, "Smartphone", 699.99));
        products.add(new Product(3, "Tablet", 329.99));
        products.add(new Product(4, "Headphones", 89.99));
        products.add(new Product(5, "Keyboard", 49.99));

        return products;
    }
}