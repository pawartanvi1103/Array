
import java.util.Scanner;

public class StringAllOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String:");
        String str = sc.nextLine();

        int choice;

        do {

            System.out.println("\n----- STRING OPERATIONS -----");
            System.out.println("1. Convert to Uppercase");
            System.out.println("2. Convert to Lowercase");
            System.out.println("3. Find Length");
            System.out.println("4. Remove Extra Spaces (Trim)");
            System.out.println("5. Find Substring");
            System.out.println("6. Find Character at Index");
            System.out.println("7. Concatenate Two Strings");
            System.out.println("8. Compare Two Strings");
            System.out.println("9. Check Contains");
            System.out.println("10. Find Character or Word");
            System.out.println("11. Replace Character");
            System.out.println("12. Check Starts With");
            System.out.println("13. Check Ends With");
            System.out.println("14. Reverse String");
            System.out.println("15. Display Original String");
            System.out.println("16. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Uppercase: " + str.toUpperCase());
                    break;

                case 2:
                    System.out.println("Lowercase: " + str.toLowerCase());
                    break;

                case 3:
                    System.out.println("Length: " + str.length());
                    break;

                case 4:
                    System.out.println("Trimmed String: [" + str.trim() + "]");
                    break;

                case 5:
                    System.out.println("Enter starting index:");
                    int start = sc.nextInt();

                    System.out.println("Enter ending index:");
                    int end = sc.nextInt();
                    sc.nextLine();

                    if (start >= 0 && start <= end && end <= str.length()) {
                        System.out.println("Substring: " + str.substring(start, end));
                    } else {
                        System.out.println("Invalid indexes!");
                    }
                    break;

                case 6:
                    System.out.println("Enter index:");
                    int index = sc.nextInt();
                    sc.nextLine();

                    if (index >= 0 && index < str.length()) {
                        System.out.println("Character: " + str.charAt(index));
                    } else {
                        System.out.println("Invalid index!");
                    }
                    break;

                case 7:
                    System.out.println("Enter another String:");
                    String str2 = sc.nextLine();

                    System.out.println("Concatenated String: " + str.concat(str2));
                    break;

                case 8:
                    System.out.println("Enter another String:");
                    String compare = sc.nextLine();

                    if (str.equals(compare)) {
                        System.out.println("Both Strings are equal");
                    } else {
                        System.out.println("Both Strings are not equal");
                    }
                    break;

                case 9:
                    System.out.println("Enter word to check:");
                    String word = sc.nextLine();

                    System.out.println("Contains: " + str.contains(word));
                    break;

                case 10:
                    System.out.println("Enter character or word to find:");
                    String find = sc.nextLine();

                    System.out.println("Index: " + str.indexOf(find));
                    break;

                case 11:
                    System.out.println("Enter character to replace:");
                    char oldChar = sc.nextLine().charAt(0);

                    System.out.println("Enter new character:");
                    char newChar = sc.nextLine().charAt(0);

                    System.out.println("After replacement: " +
                                       str.replace(oldChar, newChar));
                    break;

                case 12:
                    System.out.println("Enter prefix:");
                    String prefix = sc.nextLine();

                    System.out.println("Starts with: " + str.startsWith(prefix));
                    break;

                case 13:
                    System.out.println("Enter suffix:");
                    String suffix = sc.nextLine();

                    System.out.println("Ends with: " + str.endsWith(suffix));
                    break;

                case 14:
                    String rev = "";

                    for (int i = str.length() - 1; i >= 0; i--) {
                        rev = rev + str.charAt(i);
                    }

                    System.out.println("Reverse: " + rev);
                    break;

                case 15:
                    System.out.println("Original String: " + str);
                    break;

                case 16:
                    System.out.println("Program Ended!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 16);

        sc.close();
    }
}
