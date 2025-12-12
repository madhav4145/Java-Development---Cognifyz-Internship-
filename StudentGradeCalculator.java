import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        System.out.println("=".repeat(30));
        System.out.println("Student Grade Calculator");
        System.out.println("=".repeat(30));
        System.out.print("\nEnter the number of grades: ");
        int num = sm.nextInt();        
        double[] grades = new double[num];
        double sum = 0;        
        for (int i = 0; i < num; i++) {
            System.out.print("Enter Grade " + (i + 1) + ": ");
            grades[i] = sm.nextDouble();
            sum += grades[i];
        }       
        double avg= sum / num;       
        System.out.printf("\nThe Average Grade is: %.2f%n", avg);       
        sm.close();
    }
}