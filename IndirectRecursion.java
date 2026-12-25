public class IndirectRecursion{
 static void methodA(int n){

  if(n <= 0){
  return;
 }

 System.out.println("A:" + n);
 method(n - 1);
}

static void method(int n){
 if(n <= 0){
 return;
}

System.out.println("B: " + n);
 methodA(n - 1);
}

public static void main(String[] args){
 methodA(3);
}
}