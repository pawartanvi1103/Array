public class FunctionReturnTypes{
  static void display() {
  System.out.println("Welcome to java DSa ");
}

static int add(int a, int b){
int sum = a + b;
return sum;
}

static String getName(){
 String name = "Tanvi";
 return name;
}

static Boolean checkEven(int n){
 if(n % 2 == 0){
  return true;
}else{
  return false;
}
}

public static void main(String[] args){
display();

int result = add(10, 20);
System.out.println("Addition = " + result);

String name = getName();
System.out.println("Name = " + name);

Boolean answer = checkEven(10);
System.out.println("Is number even? " + answer);
}
}