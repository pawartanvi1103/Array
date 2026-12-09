import java.util.Scanner;
  public class StackImplementation{
   public static void main(String[] args){
   Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
   int[] arr = new int[n];

 
   int top = -1;
   while(true){
    System.out.println("\n 1.PUSP");
    System.out.println("2. POP");
    System.out.println("3. DISPLAY");
    System.out.println("4. EXIT");


   System.out.println("Enetr your choice :");
   int choice = sc.nextInt();

   switch(choice){
     //push
    case 1:
     if(top == n - 1){
      System.out.println("Stack overflow");
    }else{
      System.out.println("Enter value :");
      int value = sc.nextInt();
      top++;
      arr[top] = value;
      System.out.println("data inserted ");
    }
      break;

    
    //pop
   
    case 2:
    if(top == -1){
        System.out.println("Stack is empty");
    } else {
        System.out.println("Removed element: " + arr[top]);
        top--;
    }
    break;

    case 3:
     if(top == -1){
      System.out.print("Stack is empty ");
     }
      else{
         System.out.print("Stack element:");
      for(int i = top; i >= 0; i--){
      System.out.println(arr[i]);
    }
   }
    break;
   
     case 4:
       System.out.println("Program ended ");
        return;
 
      default:
         System.out.print("Wrong choice ");
      }
    }
   }
  }












