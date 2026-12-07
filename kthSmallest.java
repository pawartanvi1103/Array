import java.util.Scanner;
public class kthSmallest{
 public static void main(String[] args){
 Scanner sc = new Scanner(System.in);

 System.out.print("enter array size :");
 int n = sc.nextInt();
 int[] arr = new int[n];

  System.out.println("Enter array element :");
  for(int i = 0; i<n; i++){
  arr [i] = sc.nextInt();
  }

  System.out.print("Enter k :");
  int k = sc.nextInt();

  for(int i = 0; i<n-1; i++){
    for(int j=0; j<n-1-i; j++){
    if(arr[j] > arr[j + 1]){
    int temp = arr[j];
    arr[j] = arr[j + 1];
    arr[j + 1] = temp;
}
}
}
  if(k >= 1 && k <= n){
   System.out.println(k + "th largest elemnt:" + arr[k-1]);
  }else{
    System.out.println("invalid k");
}
}
}

  