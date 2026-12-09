
import java.util.Scanner;

public class QueueImplementation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        int front = 0;
        int rear = -1;

        int choice;

        do {
            System.out.println("\n1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Display");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    if (rear == arr.length - 1) {
                        System.out.println("Queue is full");
                    }
                    else {
                        if (front > rear) {
                            front = 0;
                            rear = -1;
                        }

                        System.out.print("Enter value: ");
                        int value = sc.nextInt();

                        rear++;
                        arr[rear] = value;

                        System.out.println("Inserted successfully");
                    }
                    break;

                case 2:

                    if (front > rear) {
                        System.out.println("Queue is empty");
                    }
                    else {
                        System.out.println("Removed value: " + arr[front]);
                        front++;
                    }
                    break;

                case 3:

                    if (front > rear) {
                        System.out.println("Queue is empty");
                    }
                    else {
                        for (int i = front; i <= rear; i++) {
                            System.out.print(arr[i] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 4:
                    System.out.println("Program ended");
                    break;

                default:
                    System.out.println("Wrong choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
