import java.util.ArrayList;
import java.util.Scanner;

// Product class
class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

// Main class
public class SupermarketBilling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        int choice;
        double discount = 0;

        do {
            System.out.println("\n===== SUPERMARKET SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Cart");
            System.out.println("4. Apply Discount");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    cart.add(new Product(id, name, price, qty));
                    System.out.println("Product Added!");
                    break;

                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < cart.size(); i++) {
                        if (cart.get(i).id == removeId) {
                            cart.remove(i);
                            found = true;
                            System.out.println("Product Removed!");
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Product not found!");
                    break;

                case 3:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty!");
                    } else {
                        System.out.println("\n--- CART ---");
                        for (Product p : cart) {
                            System.out.println(p.id + " | " + p.name + " | ₹" + p.price + " | Qty: " + p.quantity);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Discount %: ");
                    discount = sc.nextDouble();
                    break;

                case 5:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty!");
                        break;
                    }

                    double subtotal = 0;

                    System.out.println("\n======= BILL =======");
                    for (Product p : cart) {
                        double total = p.price * p.quantity;
                        subtotal += total;

                        System.out.println(p.name + " - ₹" + p.price + " x " + p.quantity + " = ₹" + total);
                    }

                    double tax = subtotal * 0.05;
                    double discountAmount = subtotal * discount / 100;
                    double finalTotal = subtotal + tax - discountAmount;

                    System.out.println("-------------------");
                    System.out.println("Subtotal: ₹" + subtotal);
                    System.out.println("GST (5%): ₹" + tax);
                    System.out.println("Discount: ₹" + discountAmount);
                    System.out.println("TOTAL: ₹" + finalTotal);
                    System.out.println("===================");
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
}