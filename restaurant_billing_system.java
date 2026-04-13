import java.util.*;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class OrderItem {
    MenuItem item;
    int quantity;

    OrderItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    double getTotal() {
        return item.price * quantity;
    }
}

public class RestaurantBillingSystem {

    static List<MenuItem> menu = new ArrayList<>();
    static List<OrderItem> order = new ArrayList<>();
    static final double GST = 0.05; // 5% GST

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Default Menu
        menu.add(new MenuItem("Burger", 120));
        menu.add(new MenuItem("Pizza", 250));
        menu.add(new MenuItem("Pasta", 180));
        menu.add(new MenuItem("Coke", 50));

        int choice;

        do {
            System.out.println("\n--- Restaurant Billing System ---");
            System.out.println("1. Show Menu");
            System.out.println("2. Add Item to Order");
            System.out.println("3. Remove Item from Order");
            System.out.println("4. View Bill");
            System.out.println("5. Add Menu Item");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showMenu();
                    break;
                case 2:
                    addItem(sc);
                    break;
                case 3:
                    removeItem(sc);
                    break;
                case 4:
                    generateBill();
                    break;
                case 5:
                    addMenuItem(sc);
                    break;
                case 6:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    static void showMenu() {
        System.out.println("\n--- Menu ---");
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i).name + " - ₹" + menu.get(i).price);
        }
    }

    static void addItem(Scanner sc) {
        showMenu();
        System.out.print("Select item number: ");
        int itemNo = sc.nextInt();

        if (itemNo < 1 || itemNo > menu.size()) {
            System.out.println("Invalid item!");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        order.add(new OrderItem(menu.get(itemNo - 1), qty));
        System.out.println("Item added to order!");
    }

    static void removeItem(Scanner sc) {
        if (order.isEmpty()) {
            System.out.println("Order is empty!");
            return;
        }

        System.out.println("\n--- Your Order ---");
        for (int i = 0; i < order.size(); i++) {
            System.out.println((i + 1) + ". " + order.get(i).item.name);
        }

        System.out.print("Enter item number to remove: ");
        int itemNo = sc.nextInt();

        if (itemNo < 1 || itemNo > order.size()) {
            System.out.println("Invalid choice!");
            return;
        }

        order.remove(itemNo - 1);
        System.out.println("Item removed!");
    }

    static void generateBill() {
        if (order.isEmpty()) {
            System.out.println("No items ordered!");
            return;
        }

        double subtotal = 0;
        System.out.println("\n--- Bill ---");
        System.out.println("Item\tQty\tPrice\tTotal");

        for (OrderItem o : order) {
            double total = o.getTotal();
            subtotal += total;
            System.out.println(o.item.name + "\t" + o.quantity + "\t" + o.item.price + "\t" + total);
        }

        double gstAmount = subtotal * GST;
        double finalTotal = subtotal + gstAmount;

        System.out.println("----------------------------");
        System.out.println("Subtotal: ₹" + subtotal);
        System.out.println("GST (5%): ₹" + gstAmount);
        System.out.println("Final Total: ₹" + finalTotal);
    }

    static void addMenuItem(Scanner sc) {
        sc.nextLine(); // clear buffer
        System.out.print("Enter item name: ");
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        menu.add(new MenuItem(name, price));
        System.out.println("Menu item added!");
    }
}
