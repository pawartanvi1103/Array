import java.util.Scanner;
 public class SortArray0{
   public static void main(String[] args){
   Scanner sc = new Scanner(System.in);

  System.out.print("Enter array size :");
  int n = sc.nextInt();
  int[] arr = new int[n];

  System.out.println("enter array elemnt :");
  for(int i =0; i<n; i++){
   arr[i] = sc.nextInt();
  }


   int count0 = 0;
        int count1 = 0;
        int count2 = 0;

   for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 0) {
                count0++;
            }
            else if (arr[i] == 1) {
                count1++;
            }
            else if (arr[i] == 2) {
                count2++;
            }
        }

        int index = 0;

        // Insert 0s
        while (count0 > 0) {
            arr[index] = 0;
            index++;
            count0--;
        }

        // Insert 1s
        while (count1 > 0) {
            arr[index] = 1;
            index++;
            count1--;
        }

        // Insert 2s
        while (count2 > 0) {
            arr[index] = 2;
            index++;
            count2--;
        }

        // Print array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}








