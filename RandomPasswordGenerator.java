import java.util.Scanner;
import java.util.Random;
public class RandomPasswordGenerator {
    public static void main(String[] args) {
        Scanner sp = new Scanner(System.in);
        Random rdm= new Random();    
        System.out.println("=".repeat(30));
        System.out.println("Random Password Generator");
        System.out.println("=".repeat(30));
        System.out.print("\nEnter the desired length of the password: ");
        int length = sp.nextInt();       
        System.out.print("Include numbers (y/n): ");
        boolean includeNum = sp.next().toLowerCase().charAt(0) == 'y';      
        System.out.print("Include lowercase letters (y/n): ");
        boolean includeLow = sp.next().toLowerCase().charAt(0) == 'y';        
        System.out.print("Include uppercase letters (y/n): ");
        boolean includeUp = sp.next().toLowerCase().charAt(0) == 'y';       
        System.out.print("Include special characters (y/n): ");
        boolean includeSpl = sp.next().toLowerCase().charAt(0) == 'y';        
        StringBuilder chars = new StringBuilder();
        if (includeNum) chars.append("0123456789");
        if (includeLow) chars.append("abcdefghijklmnopqrstuvwxyz");
        if (includeUp) chars.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ");
        if (includeSpl) chars.append("!@#$%^&*()_+-=[]{}|;':,.<>?");       
        if (chars.length() == 0) {
            System.out.println("At least one character type must be selected.");
            return;
        }        
        StringBuilder password = new StringBuilder();    
        for (int i = 0; i < length; i++) {
            int index = rdm.nextInt(chars.length());
            password.append(chars.charAt(index));
        }       
        System.out.println("\nGenerated password: " + password.toString());     
        sp.close();
    }
}