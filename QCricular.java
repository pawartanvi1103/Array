import java.util.Scanner;
 public class QCricular{
  public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int q[] = new int[5];
        int front = -1, rear = -1;

        do {
            System.out.println("\n1. INSERT");
            System.out.println("2. DELETE");
            System.out.println("3. DISPLAY");
            System.out.println("4. EXIT");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if ((rear + 1) % q.length == front) {
                        System.out.println("Queue is Full");
                    }
                    else {
                        System.out.print("Enter value: ");
                        int value = sc.nextInt();

                        if (front == -1)
                            front = 0;

                        rear = (rear + 1) % q.length;
                        q[rear] = value;

                        System.out.println("Inserted");
                    }
                    break;

                case 2:
                    if (front == -1) {
                        System.out.println("Queue is Empty");
                    }
                    else {
                        System.out.println("Deleted: " + q[front]);

                        if (front == rear) {
                            front = rear = -1;
                        }
                        else {
                            front = (front + 1) % q.length;
                        }
                    }
                    break;

                case 3:
                    if (front == -1) {
                        System.out.println("Queue is Empty");
                    }
                    else {
                        int i = front;

                        while (true) {
                            System.out.print(q[i] + " ");

                            if (i == rear)
                                break;

                            i = (i + 1) % q.length;
                        }
                    }
                    System.out.println();
                    break;

                case 4:
                    System.out.println("Program Ended");
                    sc.close();
                    return;

                default:
                    System.out.println("Wrong Choice");
            }

        } while (true);
    }
}