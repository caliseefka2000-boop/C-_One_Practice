import java.util.Scanner;

public class CircularQueue {

    static int[] queue;
    static int front = -1;
    static int rear = -1;
    static int count = 0;
    static int capacity;


    static boolean isEmpty() {
        return count == 0;
    }


    static boolean isFull() {
        return count == capacity;
    }


    static void enqueue(int value) {

        if (isFull()) {
            System.out.println("Error: Queue is full!");
            return;
        }


        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;

            if (queue[index] == value) {
                System.out.println("Error: Duplicate value!");
                return;
            }
        }

        if (isEmpty()) {
            front = 0;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;
        count++;

        System.out.println(value + " inserted successfully.");
    }


    static void dequeue() {

        if (isEmpty()) {
            System.out.println("Error: Queue is empty!");
            return;
        }

        System.out.println("Deleted element: " + queue[front]);

        front = (front + 1) % capacity;
        count--;

        if (count == 0) {
            front = -1;
            rear = -1;
        }
    }


    static void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("Queue elements:");

        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            System.out.print(queue[index] + " ");
        }

        System.out.println();
    }


    static void search(int value) {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;

            if (queue[index] == value) {
                System.out.println(value + " found in the queue.");
                return;
            }
        }

        System.out.println(value + " not found in the queue.");
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter queue capacity: ");
        capacity = input.nextInt();

        if (capacity <= 0) {
            System.out.println("Capacity must be greater than zero.");
            input.close();
            return;
        }

        queue = new int[capacity];

        int choice, value;

        do {
            System.out.println("\n= CIRCULAR QUEUE MENU");
            System.out.println("1. Insert (Enqueue)");
            System.out.println("2. Delete (Dequeue)");
            System.out.println("3. Display Queue");

            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    value = input.nextInt();
                    enqueue(value);
                    break;

                case 2:
                    dequeue();
                    break;

                case 3:
                    display();
                    break;

                case 4:
                    System.out.print("Enter value to search: ");
                    value = input.nextInt();
                    search(value);
                    break;

                case 5:
                    if (isEmpty())
                        System.out.println("Queue is empty.");
                    else
                        System.out.println("Queue is not empty.");
                    break;

                case 6:
                    if (isFull())
                        System.out.println("Queue is full.");
                    else
                        System.out.println("Queue is not full.");
                    break;

                case 7:
                    System.out.println("Program ended.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        input.close();
    }
}
