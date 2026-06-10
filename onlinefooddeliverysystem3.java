import java.util.Scanner;

// FoodItem Class
class FoodItem {
    private String itemName;
    private double price;

    public FoodItem(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }
}

// Restaurant Class
class Restaurant {
    private String name;
    private FoodItem[] menu;

    public Restaurant(String name, FoodItem[] menu) {
        this.name = name;
        this.menu = menu;
    }

    public String getName() {
        return name;
    }

    public FoodItem[] getMenu() {
        return menu;
    }

    public void displayMenu() {
        System.out.println("\n===== " + name + " Menu =====");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " +
                    menu[i].getItemName() +
                    " - ₹" + menu[i].getPrice());
        }
    }
}

// Order Class
class Order {
    private FoodItem[] items;
    private int[] quantities;
    private int count;

    private double subtotal;
    private double deliveryCharge;
    private double tax;
    private double total;

    public Order(int maxItems) {
        items = new FoodItem[maxItems];
        quantities = new int[maxItems];
        count = 0;
    }

    public void addItem(FoodItem item, int quantity) {
        items[count] = item;
        quantities[count] = quantity;
        count++;
    }

    public void calculateTotal() {
        subtotal = 0;

        for (int i = 0; i < count; i++) {
            subtotal += items[i].getPrice() * quantities[i];
        }

        // Delivery Charge
        if (subtotal > 500) {
            deliveryCharge = 0;
        } else {
            deliveryCharge = 50;
        }

        // GST 5%
        tax = subtotal * 0.05;

        total = subtotal + deliveryCharge + tax;
    }

    public void displaySummary() {
        System.out.println("\n===== Order Summary =====");

        for (int i = 0; i < count; i++) {
            double itemTotal =
                    items[i].getPrice() * quantities[i];

            System.out.println(items[i].getItemName() +
                    " x" + quantities[i] +
                    " = ₹" + itemTotal);
        }

        System.out.println("--------------------------");
        System.out.println("Subtotal : ₹" + subtotal);
        System.out.println("Delivery : ₹" + deliveryCharge);
        System.out.println("GST (5%) : ₹" + tax);
        System.out.println("--------------------------");
        System.out.println("Total Amount : ₹" + total);
        System.out.println("==========================");
    }
}

// Main Class
public class OnlineFoodDeliverySystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FoodItem[] menu = {
                new FoodItem("Burger", 150),
                new FoodItem("Pizza", 250),
                new FoodItem("Pasta", 180),
                new FoodItem("Sandwich", 120)
        };

        Restaurant restaurant =
                new Restaurant("Food Hub", menu);

        restaurant.displayMenu();

        Order order = new Order(10);

        char choice;

        do {
            System.out.print("\nEnter item number: ");
            int itemNo = sc.nextInt();

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            order.addItem(menu[itemNo - 1], qty);

            System.out.print("Add more items? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        order.calculateTotal();
        order.displaySummary();

        sc.close();
    }
}