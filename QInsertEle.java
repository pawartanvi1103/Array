import java.util.Scanner;
 public class QInsertEle{
   public static void main(String[] args){
   
  Scanner sc = new Scanner(System.in);

  int arr[] = new int[5];
  int rear = -1;
  
  System.out.println("Enter value that inserted :");
  int value = sc.nextInt();
  if(rear == arr.length - 1){
   System.out.print("Q is full");
 }else{
   rear++;
   arr[rear] = value;
}

System.out.println("Inserted =" + arr[rear]);
}
}