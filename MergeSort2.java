
import java.util.Scanner;

public class MergeSort2 {

    // Divide the array
    static void mergeSort(int arr[], int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);

            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    // Merge two sorted parts
    static void merge(int arr[], int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int a[] = new int[n1];
        int b[] = new int[n2];

        // Copy elements into first array
        for (int i = 0; i < n1; i++) {
            a[i] = arr[left + i];
        }

        // Copy elements into second array
        for (int j = 0; j < n2; j++) {
            b[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Compare and merge
        while (i < n1 && j < n2) {

            if (a[i] <= b[j]) {
                arr[k] = a[i];
                i++;
            } else {
                arr[k] = b[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements of first array
        while (i < n1) {
            arr[k] = a[i];
            i++;
            k++;
        }

        // Copy remaining elements of second array
        while (j < n2) {
            arr[k] = b[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Before sorting:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        mergeSort(arr, 0, n - 1);

        System.out.println("\nAfter sorting:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
