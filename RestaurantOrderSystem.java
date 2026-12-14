import java.util.Scanner;

public class RestaurantOrderSystem {

    static Scanner input = new Scanner(System.in);

    // =============== ORDER CLASS ===============
    static class Order {
        int orderId;
        String customerName;
        String foodName;
        double price;

        Order(int orderId, String customerName,
              String foodName, double price) {

            this.orderId = orderId;
            this.customerName = customerName;
            this.foodName = foodName;
            this.price = price;
        }

        public String toString() {
            return "Order ID: " + orderId +
                    "\nCustomer Name: " + customerName +
                    "\nFood Name: " + foodName +
                    "\nPrice: $" + String.format("%.2f", price);
        }
    }

    // =============== CIRCULAR QUEUE CLASS ===============
    static class CircularQueue<T> {

        private final int SIZE;
        private int front, rear, counter;
        private T[] Queue;

        @SuppressWarnings("unchecked")
        CircularQueue(int capacity) {
            SIZE = capacity;
            Queue = (T[]) new Object[SIZE];
            front = rear = counter = 0;
        }

        public int size() {
            return counter;
        }

        public boolean isEmpty() {
            return counter == 0;
        }

        public boolean isFull() {
            return counter == SIZE;
        }

        // ENQUEUE
        public void enqueue(T element) {

            if (isFull()) {
                System.out.println("Queue is Full!");
                return;
            }

            Queue[rear] = element;
            rear = (rear + 1) % SIZE;
            counter++;

            System.out.println("Order added successfully!");
        }

        // DEQUEUE
        public T dequeue() {

            if (isEmpty()) {
                return null;
            }

            T element = Queue[front];
            Queue[front] = null;

            front = (front + 1) % SIZE;
            counter--;

            return element;
        }

        // FIRST ORDER
        public T first() {

            if (isEmpty()) {
                return null;
            }

            return Queue[front];
        }

        // LAST ORDER
        public T last() {

            if (isEmpty()) {
                return null;
            }

            int lastIndex = (rear - 1 + SIZE) % SIZE;

            return Queue[lastIndex];
        }

        // CHECK DUPLICATE ORDER ID
        public boolean contains(int id) {

            int index = front;

            for (int i = 0; i < counter; i++) {

                Order order = (Order) Queue[index];

                if (order.orderId == id) {
                    return true;
                }

                index = (index + 1) % SIZE;
            }

            return false;
        }

        // CLEAR ALL ORDERS
        public void clear() {

            for (int i = 0; i < SIZE; i++) {
                Queue[i] = null;
            }

            front = rear = counter = 0;
        }
    }

    // =============== INPUT METHODS ===============

    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextInt()) {
                int value = input.nextInt();
                input.nextLine();
                return value;
            }

            System.out.println("Please enter a valid number!");
            input.nextLine();
        }
    }

    static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                input.nextLine();
                return value;
            }

            System.out.println("Please enter a valid price!");
            input.nextLine();
        }
    }

    // =============== MAIN METHOD ===============

    public static void main(String[] args) {

        // Maximum 10 Orders
        CircularQueue<Order> orders = new CircularQueue<>(10);

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println(" RESTAURANT ORDER MANAGEMENT SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Add New Order");
            System.out.println("2. Display First Order");
            System.out.println("3. Display Last Order");
            System.out.println("4. Process First Order");
            System.out.println("5. Count Pending Orders");
            System.out.println("6. Remaining Orders");
            System.out.println("7. Clear All Orders");
            System.out.println("0. Exit");

            System.out.println("====================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                // 1. ADD MULTIPLE ORDERS
                case 1:

                    int available = 10 - orders.size();

                    if (available == 0) {
                        System.out.println("Queue is Full! Maximum 10 orders.");
                        break;
                    }

                    int quantity = readInt(
                            "How many orders do you want to add? ");

                    if (quantity <= 0) {
                        System.out.println("Invalid quantity!");
                        break;
                    }

                    if (quantity > available) {
                        System.out.println(
                                "Only " + available + " spaces available!");
                        break;
                    }

                    for (int i = 1; i <= quantity; i++) {

                        System.out.println(
                                "\n========== ORDER " + i + " ==========");

                        int id;

                        while (true) {

                            id = readInt("Enter Order ID: ");

                            if (id <= 0) {
                                System.out.println(
                                        "Order ID must be positive!");
                            } else if (orders.contains(id)) {
                                System.out.println(
                                        "Duplicate Order ID! Try again.");
                            } else {
                                break;
                            }
                        }

                        String name;

                        do {
                            System.out.print("Enter Customer Name: ");
                            name = input.nextLine().trim();

                            if (name.isEmpty()) {
                                System.out.println(
                                        "Customer name cannot be empty!");
                            }

                        } while (name.isEmpty());

                        String food;

                        do {
                            System.out.print("Enter Food Name: ");
                            food = input.nextLine().trim();

                            if (food.isEmpty()) {
                                System.out.println(
                                        "Food name cannot be empty!");
                            }

                        } while (food.isEmpty());

                        double price;

                        do {
                            price = readDouble("Enter Price: $");

                            if (price < 0) {
                                System.out.println(
                                        "Price cannot be negative!");
                            }

                        } while (price < 0);

                        Order newOrder =
                                new Order(id, name, food, price);

                        orders.enqueue(newOrder);
                    }

                    break;

                // 2. DISPLAY FIRST ORDER
                case 2:

                    Order firstOrder = orders.first();

                    if (firstOrder == null) {

                        System.out.println("No orders available.");

                    } else {

                        System.out.println("\n========== FIRST ORDER ==========");
                        System.out.println(firstOrder);
                    }

                    break;

                // 3. DISPLAY LAST ORDER
                case 3:

                    Order lastOrder = orders.last();

                    if (lastOrder == null) {

                        System.out.println("No orders available.");

                    } else {

                        System.out.println("\n========== LAST ORDER ==========");
                        System.out.println(lastOrder);
                    }

                    break;

                // 4. PROCESS FIRST ORDER
                case 4:

                    Order processed = orders.dequeue();

                    if (processed == null) {

                        System.out.println("No orders to process.");

                    } else {

                        System.out.println(
                                "\nOrder processed successfully!");

                        System.out.println(processed);
                    }

                    break;

                // 5. COUNT PENDING ORDERS
                case 5:

                    System.out.println(
                            "Pending Orders: " + orders.size());

                    break;

                // 6. REMAINING ORDER SPACES
                case 6:

                    System.out.println(
                            "Remaining Order Spaces: " +
                            (10 - orders.size()));

                    break;

                // 7. CLEAR ALL ORDERS
                case 7:

                    if (orders.isEmpty()) {

                        System.out.println("Queue is already empty.");

                    } else {

                        orders.clear();

                        System.out.println(
                                "All orders cleared successfully!");
                    }

                    break;

                // 0. EXIT
                case 0:

                    System.out.println(
                            "Thank you for using Restaurant Order Management System!");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
