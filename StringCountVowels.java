import java.util.Scanner;
public class StringCountVowels{
  public static void main(String[] args){
  Scanner sc = new Scanner(System.in);

 System.out.println("Enter a string");
String s = sc.nextLine();

int vowels = 0;
int consonenent = 0;

for(int i =0; i < s.length(); i++){
 char ch = Character.toLowerCase(s.charAt(i));

if(ch >= 'a' && ch <= 'z'){

if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){

vowels++;
}else{
consonenent++;
}
}
}

System.out.println("Vowels :" + vowels);
System.out.println("Consonent :" + consonenent);
}
}