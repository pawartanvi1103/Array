
import java.util.Scanner;

public class QDeleteEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];
        int n = 5;

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter value to delete:");
        int value = sc.nextInt();

        int pos = -1;

        // Find the value
        for (int i = 0; i < n; i++) {
            if (arr[i] == value) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Value not found!");
        } else {
            // Shift elements to the left
            for (int i = pos; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }

            n--;

            System.out.println("Array after deletion:");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }

        sc.close();
    }
}
