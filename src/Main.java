import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.*;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Medicine> medicines = new ArrayList<>();
        Admin.initializeSampleMedicines(medicines);

        while (true) {
            System.out.println("\n=== Medicine Shop Management System ===");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {
                case 1 -> Admin.adminLogin();
                case 2 -> User.userMenu();
                case 3 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    public static class Medicine {
        private int code;
        private String name;
        private int quantity;
        private double price;
        private String category;
        private String expiryDate;

        public Medicine(int code, String name, int quantity, double price, String category, String expiryDate) {
            this.code = code;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
            this.category = category;
            this.expiryDate = expiryDate;
        }

        // Getter methods
        public int getCode() {
            return code;
        }

        public String getName() {
            return name;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getPrice() {
            return price;
        }

        public String getCategory() {
            return category;
        }

        public String getExpiryDate() {
            return expiryDate;
        }

        // Setter for quantity (to update after selling)
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        // Display method for listing medicines
        public void display(int serial) {
            System.out.printf("%-5d %-6d %-20s %-8d %-10.2f %-15s %-12s\n",
                    serial, code, name, quantity, price, category, expiryDate);
        }
    }


    public class HealthTips {
        public static void showRandomTip() {
            String[] tips = {
                    "💧 Stay hydrated and drink 8 glasses of water a day.",
                    "🧼 Wash your hands before taking any medicine.",
                    "⏰ Take your antibiotics at the same time daily.",
                    "😴 Get at least 7-8 hours of sleep.",
                    "🍎 Eat fresh fruits and vegetables daily.",
                    "🚶‍♂️ Walk for at least 30 minutes every day.",
                    "🩺 Follow the dosage exactly as prescribed by your doctor."
            };
            Random rand = new Random();
            int index = rand.nextInt(tips.length);
            System.out.println("\n💡 Health Tip: " + tips[index]);
        }
    }


    public static class Delivery {
        private static int deliveryCounter = 1;
        public static ArrayList<Delivery> deliveryList = new ArrayList<>();

        String deliveryId;
        int orderId;
        String userName;
        private String address;
        private String phoneNumber;
        private double deliveryFee;
        private String deliveryTime;
        String status;

        public Delivery(int orderId, String userName, String address, String phoneNumber, boolean isInsideDhaka) {
            this.orderId = orderId;
            this.userName = userName;
            this.address = address;
            this.phoneNumber = phoneNumber;
            this.deliveryFee = isInsideDhaka ? 50 : 100;
            this.deliveryId = generateDeliveryId();
            this.status = "pending";
            this.deliveryTime = new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm").format(new java.util.Date());
            deliveryList.add(this); // add to delivery list
        }


        public static String generateDeliveryId()
        {
            return "D" + (deliveryCounter++);
        }

        public static void showAllDeliveriesAndUpdateStatus() {
            Scanner sc = new Scanner(System.in);
            if (deliveryList.isEmpty()) {
                System.out.println("No deliveries found.");
                return;
            }

            System.out.println("=== All Deliveries ===");
            for (int i = 0; i < deliveryList.size(); i++) {
                Delivery d = deliveryList.get(i);
                System.out.println((i + 1) + ". " + d);
            }

            System.out.print("\nDo you want to update any delivery status? (yes/no): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("yes")) {
                System.out.print("Enter serial number to update: ");
                int index = sc.nextInt();
                sc.nextLine(); // consume newline

                if (index >= 1 && index <= deliveryList.size()) {
                    Delivery selected = deliveryList.get(index - 1);
                    System.out.print("Enter new status (pending/delivered/cancel): ");
                    String newStatus = sc.nextLine();
                    selected.setStatus(newStatus);
                    System.out.println("Delivery status updated.");
                } else {
                    System.out.println("Invalid selection.");
                }
            }
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String toString() {
            return "Delivery ID: " + deliveryId +
                    ", Order ID: " + orderId +
                    ", User: " + userName +
                    ", Address: " + address +
                    ", Phone: " + phoneNumber +
                    ", Fee: " + deliveryFee +
                    ", Time: " + deliveryTime +
                    ", Status: " + status;
        }

        public double getDeliveryFee() {
            return deliveryFee;
        }

        public void showDeliveryDetails() {
            System.out.println("Delivery ID: " + deliveryId);
            System.out.println("Order ID: " + orderId);
            System.out.println("User: " + userName);
            System.out.println("Address: " + address);
            System.out.println("Phone: " + phoneNumber);
            System.out.println("Delivery Fee: " + deliveryFee);
            System.out.println("Delivery Time: " + deliveryTime);
            System.out.println("Status: " + status);

            System.out.println("Ordered Medicines:");
            for (Order order : Order.getOrdersByOrderId(orderId)) {
                System.out.printf("  - %s | Qty: %d | Unit Price: %.2f | Total: %.2f\n",
                        order.itemName, order.quantity, order.unitPrice, order.totalPrice);
            }
        }

    }


    public class User {
        static Scanner input = new Scanner(System.in);
        static HashMap<String, String> users = new HashMap<>();
        static HashMap<String, List<Order>> orderHistory = new HashMap<>();
        static boolean justRegistered = false;

        public static void userMenu() {
            while (true) {
                System.out.println("\n=== User Panel ===");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Back");

                System.out.print("Choose option: ");
                int choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1: register(); break;
                    case 2: login(); break;
                    case 3: return;
                    default: System.out.println("Invalid option.");
                }
            }
        }

        public static void register() {
            System.out.print("Choose a username: ");
            String username = input.nextLine();
            System.out.print("Choose a password: ");
            String password = input.nextLine();
            users.put(username, password);
            System.out.println("Registration successful!");
            justRegistered = true;
        }

        public static void login() {
            System.out.print("Enter username: ");
            String username = input.nextLine();
            System.out.print("Enter password: ");
            String password = input.nextLine();

            if (users.containsKey(username) && users.get(username).equals(password)) {
                System.out.println("Login successful!");
                afterLogin(username);
            } else {
                System.out.println("Invalid credentials.");
            }
        }

        public static void afterLogin(String username) {
            while (true) {
                System.out.println("\n=== User Menu ===");
                System.out.println("1. View Medicines");
                System.out.println("2. Order Medicines");
                System.out.println("3. Search Medicine");
                System.out.println("4. View Order History");
                System.out.println("5. Back");
                System.out.print("Choose option: ");
                int choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1:
                        Admin.viewMedicines();
                        break;
                    case 2:
                        placeOrder(username);
                        break;
                    case 3:
                        Admin.searchMedicine();
                        break;
                    case 4:
                        showOrderHistory(username);
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            }
        }

        public static void placeOrder(String username) {
            List<Order> currentOrders = new ArrayList<>();
            double totalBill = 0;

            while (true) {
                Admin.viewMedicines();
                System.out.println("Enter 0 to go back.");
                System.out.print("Enter medicine code to order: ");
                int code = input.nextInt();
                if (code == 0) break;

                System.out.print("Enter quantity: ");
                int qty = input.nextInt();
                input.nextLine();

                Medicine selected = null;
                for (Medicine m : Admin.getMedicines()) {
                    if (m.getCode() == code) {
                        selected = m;
                        break;
                    }
                }

                if (selected == null || selected.getQuantity() < qty) {
                    System.out.println("Invalid code or insufficient quantity.");
                    continue;
                }

                double itemPrice = selected.getPrice() * qty;
                totalBill += itemPrice;

                Order order = new Order(selected.getName(), qty, selected.getPrice(), itemPrice);
                currentOrders.add(order);
                Admin.updateMedicineStock(code, qty);

                System.out.printf("Ordered: %s | Qty: %d | Price: %.2f\n", selected.getName(), qty, itemPrice);

                System.out.print("Do you want to order more? (yes/no): ");
                String more = input.nextLine().toLowerCase();
                if (!more.equals("yes")) {
                    break;
                }
            }

            if (currentOrders.isEmpty()) return;

            System.out.print("Are you sure you want to place the order? (yes/no): ");
            String confirm = input.nextLine().toLowerCase();
            if (!confirm.equals("yes")) {
                System.out.println("❌ Order cancelled.");
                return;
            }

            // ✅ Now ask delivery details
            System.out.print("Enter your name          : ");
            String name = input.nextLine();
            System.out.print("Enter delivery address   : ");
            String address = input.nextLine();
            System.out.print("Enter phone number       : ");
            String phone = input.nextLine();
            System.out.print("Is the address inside Dhaka? (yes/no): ");
            boolean isInsideDhaka = input.nextLine().toLowerCase().equals("yes");

            // Pick first order ID to represent whole order group
            int orderId = Order.orderCounter++;
            Delivery delivery = new Delivery(orderId, name, address, phone, isInsideDhaka);

            // Assign delivery object to all items in currentOrders
            for (Order o : currentOrders) {
                o.orderId = orderId;
                o.setDelivery(delivery);
            }

            // ✅ Final Bill with delivery
            System.out.println("\n--- Final Bill Slip ---");
            System.out.println("Order ID: #" + orderId);
            for (Order o : currentOrders) {
                System.out.printf("Item: %s | Qty: %d | Unit Price: %.2f | Total: %.2f\n",
                        o.itemName, o.quantity, o.unitPrice, o.totalPrice);
            }

            System.out.printf("Medicine Total     : %.2f\n", totalBill);
            System.out.printf("Delivery Charge    : %.2f\n", delivery.getDeliveryFee());
            System.out.printf("Grand Total Amount : %.2f\n", totalBill + delivery.getDeliveryFee());

            // ✅ Save to order history
            if (!orderHistory.containsKey(username)) {
                orderHistory.put(username, new ArrayList<>());
            }
            orderHistory.get(username).addAll(currentOrders);

            // ✅ Random tip
            HealthTips.showRandomTip();
        }


        public static void showOrderHistory(String username) {

            if (!orderHistory.containsKey(username) || orderHistory.get(username).isEmpty()) {
                System.out.println("No order history found.");
                return;
            }

            System.out.println("\n--- Order History ---");
            int i = 1;
            for (Order o : orderHistory.get(username)) {
                System.out.printf("%d. Item: %s | Qty: %d | Unit Price: %.2f | Total: %.2f\n",
                        i++, o.itemName, o.quantity, o.unitPrice, o.totalPrice);
            }
        }

    }


    public static class Order
    {
        public static List<Order> orderList = new ArrayList<>();

        static int orderCounter = 1;
        int orderId;
        String itemName;
        int quantity;
        double unitPrice;
        double totalPrice;
        Delivery delivery;


        public Order(String itemName, int quantity, double unitPrice, double totalPrice) {
            this.itemName = itemName;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.totalPrice = totalPrice;
            this.orderId = orderCounter++;
            orderList.add(this); // এখানে অর্ডার লিস্টে যুক্ত করা হচ্ছে
        }
        public int getOrderId() {
            return orderId;
        }

        public String getItemName() {
            return itemName;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getUnitPrice() {
            return unitPrice;
        }

        public double getTotalPrice() {
            return totalPrice;
        }

        public Delivery getDelivery() {
            return delivery;
        }

        public void setDelivery(Delivery delivery) {
            this.delivery = delivery;
        }

        public static List<Order> getOrdersByOrderId(int orderId) {
            List<Order> matchedOrders = new ArrayList<>();
            for (Order o : orderList) {
                if (o.orderId == orderId) {
                    matchedOrders.add(o);
                }
            }
            return matchedOrders;
        }
    }


    public class Admin {
        static Scanner input = new Scanner(System.in);
        static ArrayList<Medicine> medicines = new ArrayList<>();
        static int medicineCodeCounter = 1;

        static Scanner sc = new Scanner(System.in);
        static String adminUsername = "admin";
        static String adminPassword = "admin123";
        static Map<String, String> users = new HashMap<>();
        static List<Medicine> medicine = new ArrayList<>();
        static Map<String, List<Order>> orders = new HashMap<>();
        static String currentUser = "";

        static void adminLogin() {
            System.out.print("Enter admin username: ");
            String username = sc.next();
            System.out.print("Enter admin password: ");
            String password = sc.next();

            if (username.equals(adminUsername) && password.equals(adminPassword)) {
                System.out.println("Login successful!");
                adminMenu();
            } else {
                System.out.println("Incorrect credentials!");
            }
        }

        public static void adminMenu() {
            checkLowStockWarning();
            while (true) {
                System.out.println("\n=== Admin Panel ===");
                System.out.println("1. Add Medicine");
                System.out.println("2. Remove Medicine");
                System.out.println("3. View All Medicines");
                System.out.println("4. Search Medicine");
                System.out.println("5. Show All Deliveries & Update Status");
                System.out.println("6. Back");
                System.out.print("Choose option: ");
                int choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1:
                        addMedicine();
                        break;
                    case 2:
                        removeMedicine();
                        break;
                    case 3:
                        viewMedicines();
                        break;
                    case 4:
                        searchMedicine();
                        break;
                    case 5:
                        showAllDeliveriesAndUpdateStatus();
                        break;
                    case 6:
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            }
        }
        public static void showAllDeliveriesAndUpdateStatus() {
            if (Delivery.deliveryList.isEmpty()) {
                System.out.println("No deliveries yet.");
                return;
            }

            // Show all deliveries
            for (Delivery d : Delivery.deliveryList) {
                System.out.println("Delivery ID: " + d.deliveryId +
                        ", Order ID: " + d.orderId +
                        ", User: " + d.userName +
                        ", Status: " + d.status);

                d.showDeliveryDetails();
                System.out.println();
            }

            System.out.print("\nEnter Delivery ID to update status: ");
            String dId = input.nextLine();

            for (Delivery d : Delivery.deliveryList) {
                if (d.deliveryId.equalsIgnoreCase(dId)) {
                    System.out.print("Enter new status (delivered/pending/cancel): ");
                    String newStatus = input.nextLine();
                    d.status = newStatus;
                    System.out.println("Delivery status updated.");
                    return;
                }
            }

            System.out.println("Delivery ID not found.");
        }

        static void addMedicine() {
            while (true) {
                System.out.println("\nEnter 0 anytime to go back.");

                System.out.print("Enter medicine code: ");
                int code = sc.nextInt();
                if (code == 0) return;

                System.out.print("Enter medicine name: ");
                String name = sc.next();
                if (name.equals("0")) return;

                System.out.print("Enter quantity: ");
                int quantity = sc.nextInt();
                if (quantity == 0) return;

                System.out.print("Enter price: ");
                double price = sc.nextDouble();
                if (price == 0) return;

                System.out.print("Enter expiry date (dd-mm-yyyy): ");
                String expiry = sc.next();
                if (expiry.equals("0")) return;

                System.out.print("Enter category: ");
                String category = sc.next();
                if (category.equals("0")) return;

                boolean updated = false;

                // check if same code already exists
                for (Medicine m : medicines) {
                    if (m.getCode() == code) {
                        if (m.getName().equalsIgnoreCase(name) &&
                                m.getPrice() == price &&
                                m.getExpiryDate().equalsIgnoreCase(expiry) &&
                                m.getCategory().equalsIgnoreCase(category)) {

                            m.setQuantity(m.getQuantity() + quantity);
                            System.out.println("✅ Existing medicine found. Quantity updated.");
                        } else {
                            System.out.println("⚠️ Medicine code already exists with different details! Please check again.");
                        }
                        updated = true;
                        break;
                    }
                }

                if (!updated) {
                    medicines.add(new Medicine(code, name, quantity, price, category, expiry));
                    System.out.println("✅ New medicine added successfully!");
                }

                System.out.print("\n➕ Do you want to add more medicine? (yes/no): ");
                String choice = sc.next().toLowerCase();

                if (!choice.equals("yes")) {
                    System.out.println("✅ All medicines added successfully!");
                    break;
                }
            }
        }
        public static void removeMedicine() {
            viewMedicines();
            System.out.println("Enter 0 to go back.");
            System.out.print("Enter medicine code to remove: ");
            int code = input.nextInt();

            if (code == 0) return;

            boolean found = false;

            for (Medicine m : medicines) {
                if (m.getCode() == code) {
                    System.out.println("Available Quantity: " + m.getQuantity());
                    System.out.print("Enter quantity to remove: ");
                    int qtyToRemove = input.nextInt();

                    if (qtyToRemove <= 0) {
                        System.out.println("❌ Invalid quantity!");
                    } else if (qtyToRemove > m.getQuantity()) {
                        System.out.println("❌ Not enough stock to remove that quantity.");
                    } else if (qtyToRemove == m.getQuantity()) {
                        medicines.remove(m);
                        System.out.println("✅ Entire medicine stock removed and medicine deleted.");
                    } else {
                        m.setQuantity(m.getQuantity() - qtyToRemove);
                        System.out.println("✅ " + qtyToRemove + " removed. Remaining: " + m.getQuantity());
                    }

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("❌ Medicine not found.");
            }
        }

        public static void viewMedicines() {
            if (medicines.isEmpty()) {
                System.out.println("No medicines found.");
                return;
            }

            System.out.printf("\n%-5s %-6s %-20s %-8s %-10s %-15s %-12s\n",
                    "S.N", "Code", "Name", "Qty", "Price", "Category", "Expiry");
            System.out.println("-----------------------------------------------------------------------------------");

            int sn = 1;
            for (Medicine m : medicines) {
                System.out.printf("%-5d %-6d %-20s %-8d %-10.2f %-15s %-12s\n",
                        sn++, m.getCode(), m.getName(), m.getQuantity(), m.getPrice(),
                        m.getCategory(), m.getExpiryDate());
            }
        }

        public static void searchMedicine() {
            System.out.println("Enter 0 to go back.");
            System.out.print("Enter medicine name to search: ");
            String searchName = input.nextLine().toLowerCase();

            if (searchName.equals("0")) {
                return;  // User back korte used
            }

            boolean found = false;
            for (Medicine m : medicines) {
                if (m.getName().toLowerCase().contains(searchName)) {
                    System.out.println("\nMedicine Found:");
                    System.out.printf("Code: %d, Name: %s, Qty: %d, Price: %.2f, Category: %s, Expiry: %s\n-------------------------------------------------------------------------------------\n",
                            m.getCode(), m.getName(), m.getQuantity(), m.getPrice(), m.getCategory(), m.getExpiryDate());
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No medicine found with that name.");
            }
        }


        // Method to provide medicine list for User class
        public static ArrayList<Medicine> getMedicines() {
            return medicines;
        }

        // Method to update stock
        public static void updateMedicineStock(int code, int qty) {
            for (Medicine m : medicines) {
                if (m.getCode() == code) {
                    m.setQuantity(m.getQuantity() - qty);
                    break;
                }
            }
        }

        public static void checkLowStockWarning() {
            System.out.println("\n🔎 Checking for low stock medicines...");
            boolean foundLowStock = false;

            if (medicines.isEmpty()) {
                System.out.println("❌ No medicines in stock.");
                return;
            }

            for (Medicine m : medicines) {
                if (m.getQuantity() < 5) {
                    System.out.println("⚠ Low stock warning: " + m.getName() + " has only " + m.getQuantity() + " left.");
                    foundLowStock = true;
                }
            }

            if (!foundLowStock) {
                System.out.println("✅ All medicines are sufficiently stocked.\n");
            }
        }


        public static void initializeSampleMedicines(ArrayList<Medicine> medicines) {
            medicines.add(new Medicine(1, "Napa", 100, 1.5, "Paracetamol", "30-12-2028"));
            medicines.add(new Medicine(2, "Sergel", 90, 8.0, "Gastric", "30-12-2028"));

        }
    }




}
