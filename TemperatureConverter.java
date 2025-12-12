import java.util.Scanner;
public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner st = new Scanner(System.in);
        System.out.println("=".repeat(30));
        System.out.println("Temperature Convertor");
        System.out.println("=".repeat(30));
        System.out.print("\nEnter the temperature value: ");
        double temp = st.nextDouble();      
        System.out.print("Enter the unit (C for Celsius, F for Fahrenheit): ");
        char unit = st.next().toUpperCase().charAt(0);            double result;        
        if (unit == 'C') {
            result = (temp * 9.0 / 5.0) + 32;
            System.out.printf("%.2f Celsius = %.2f Fahrenheit%n", temp, result);
        }
        else if (unit == 'F') {
            result = (temp - 32) * 5.0 / 9.0;
            System.out.printf("%.2f Fahrenheit = %.2f Celsius%n", temp, result);
        }
        else {
            System.out.println("Invalid unit. Please use C or F.");
        }     
        st.close();
    }
}