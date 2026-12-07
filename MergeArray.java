import java.util.Scanner;
  public class MergeArray{
   public static void main(String[] args){
   Scanner sc = new Scanner(System.in);

   System.out.println("Enter 2 array size :");
   int n1 = sc.nextInt();
   int[] arr1 = new int[n1];

   int n2 = sc.nextInt();
   int[] arr2 = new int[n2];


   System.out.println("Enter 2 array elemnt :");
   for(int i = 0; i<n1; i++){
   arr1[i] = sc.nextInt();
   
  }

    System.out.println("Enter 2 array elemnt :");
   for(int i = 0; i<n2; i++){
   arr2[i] = sc.nextInt();
   }
   
   int[] arr3 = new int[n1 + n2];
   for(int i=0; i<n1; i++){
    arr3[i] = arr1[i];
  }

  for(int i=0; i<n2; i++){
   arr3[n1 + i] = arr2[i];
 }

  for(int i=0; i< arr3.length-1; i++){
   for(int j=0; j< arr3.length-1-i; j++){
   if(arr3[j] > arr3[j + 1]){

   int temp = arr3[j];
   arr3[j]  = arr3[j + 1];
   arr3[j + 1] = temp;
}
}
}

  System.out.println("Merged sorted array :");
  for(int i=0; i<arr3.length; i++){
   System.out.print(arr3[i] + " ");

}
}
}




