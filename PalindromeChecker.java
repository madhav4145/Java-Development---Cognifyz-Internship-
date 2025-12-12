import java.util.Scanner;
public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sw = new Scanner(System.in);  
        System.out.println("=".repeat(30));
        System.out.println("Palindrome Checker");
        System.out.println("=".repeat(30));
        System.out.print("\nEnter a word / phrase: ");
        String input = sw.nextLine();       
        String clean = input.replaceAll("\\s+", "").toLowerCase();      
        String reversed = new StringBuilder(clean).reverse().toString();      
        if (clean.equals(reversed)) {
            System.out.println("The given text is a palindrome.");
        }
        else {
            System.out.println("The given text is not a palindrome.");
        }       
        sw.close();
    }
}