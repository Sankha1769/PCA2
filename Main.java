import java.util.Scanner;

abstract class Delivery {
    private final String orderId;
    private final String customerName;
    private final double orderAmount;
    private final double distance;

    public Delivery(String orderId, String customerName,
                    double orderAmount, double distance) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderAmount = orderAmount;
        this.distance = distance;
    }

    public abstract double calculateDeliveryCharge();
    public abstract double estimatedDeliveryTime();
    public abstract String getDeliveryServiceName();

    public double calculateTotalBill() {
        return orderAmount + calculateDeliveryCharge();
    }

    public void displayBill() {
        System.out.println("~~~~~ FINAL ORDER BILL ~~~~~~~~+");
        System.out.println("Order ID             : " + orderId);
        System.out.println("Customer name        : " + customerName);
        System.out.println("Delivery service     : " + getDeliveryServiceName());
        System.out.printf ("Food order amount    : Rs. %.2f%n", orderAmount);
        System.out.printf ("Delivery distance    : %.2f km%n", distance);
        System.out.printf ("Delivery charge      : Rs. %.2f%n",
                            calculateDeliveryCharge());
        System.out.printf ("Estimated time       : %.2f minutes%n",
                            estimatedDeliveryTime());
        System.out.printf ("Total payable amount : Rs. %.2f%n",
                            calculateTotalBill());
        System.out.println("         ");
    }

    protected double getDistance() {
        return distance;
    }
}

class StandardDelivery extends Delivery {
    public StandardDelivery(String orderId, String customerName,
                            double orderAmount, double distance) {
        super(orderId, customerName, orderAmount, distance);
    }

    @Override
    public double calculateDeliveryCharge() {
        return 30 + (5 * getDistance());
    }

    @Override
    public double estimatedDeliveryTime() {
        return 20 + (5 * getDistance());
    }

    @Override
    public String getDeliveryServiceName() {
        return "Standard Delivery";
    }
}

class ExpressDelivery extends Delivery {
    public ExpressDelivery(String orderId, String customerName,
                           double orderAmount, double distance) {
        super(orderId, customerName, orderAmount, distance);
    }

    @Override
    public double calculateDeliveryCharge() {
        return 50 + (8 * getDistance());
    }

    @Override
    public double estimatedDeliveryTime() {
        return 15 + (3 * getDistance());
    }

    @Override
    public String getDeliveryServiceName() {
        return "Express Delivery";
    }
}

class PremiumDelivery extends Delivery {
    public PremiumDelivery(String orderId, String customerName,
                           double orderAmount, double distance) {
        super(orderId, customerName, orderAmount, distance);
    }

    @Override
    public double calculateDeliveryCharge() {
        return 80 + (12 * getDistance());
    }

    @Override
    public double estimatedDeliveryTime() {
        return 10 + (2 * getDistance());
    }

    @Override
    public String getDeliveryServiceName() {
        return "Premium Delivery";
    }
}

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("~~~~~ FOOD DELIVERY MANAGEMENT SYSTEM ~~~~~~");

        boolean running = true;
        while (running) {
            System.out.println("1. Place an order");
            System.out.println("2. Exit");
            int choice = readInt("Enter your choice: ", 1, 2);

            if (choice == 1) {
                placeOrder();
            } else {
                running = false;
                System.out.println("Thank you for using the system!");
            }
        }
        sc.close();
    }

    private static void placeOrder() {
        System.out.println("~~~~~~ Enter Order Details ~~~~~~~~");
        String orderId = readNonEmptyText("Enter order ID: ");
        String customerName = readNonEmptyText("Enter customer name: ");
        double orderAmount = readNonNegativeDouble("Enter food order amount (Rs.): ");
        double distance = readNonNegativeDouble("Enter delivery distance (km): ");

        System.out.println("Available Delivery Services");
        System.out.println("1. Standard Delivery (Economical)");
        System.out.println("2. Express Delivery (Faster)");
        System.out.println("3. Premium Delivery (Highest priority)");
        int serviceChoice = readInt("Select a delivery service (1-3): ", 1, 3);

        Delivery delivery;
        switch (serviceChoice) {
            case 1:
                delivery = new StandardDelivery(orderId, customerName,
                                                orderAmount, distance);
                break;
            case 2:
                delivery = new ExpressDelivery(orderId, customerName,
                                               orderAmount, distance);
                break;
            default:
                delivery = new PremiumDelivery(orderId, customerName,
                                               orderAmount, distance);
                break;
        }
        delivery.displayBill();
    }

    private static String readNonEmptyText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private static double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value) && value >= 0) return value;
                System.out.println("Enter a valid number that is zero or greater.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a numeric value.");
            }
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) return value;
                System.out.println("Choose a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Enter a whole number.");
            }
        }
    }
}
