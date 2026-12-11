
import java.util.Scanner;

public class QCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        int front = 0;
        int rear = -1;

        System.out.println("Enter 5 queue elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            rear++;
        }

        int count = 0;

        for (int i = front; i <= rear; i++) {
            count++;
        }

        System.out.println("Total elements: " + count);
    }
}
