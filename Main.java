import java.util.Scanner;

public class MultiCatchExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Taking two numbers as input
            System.out.print("Enter first number: ");
            int x = Integer.parseInt(sc.nextLine());

            System.out.print("Enter second number: ");
            int y = Integer.parseInt(sc.nextLine());

            // Division inside try block
            int z = x / y;
            System.out.println("Result of x / y = " + z);

            // BONUS: array activity
            String[] data = new String[2];
            System.out.println("Enter first value for array:");
            data[0] = sc.nextLine();

            System.out.println("Enter second value for array:");
            data[1] = sc.nextLine();

            // Trying to access 3rd element (index 2)
            System.out.println("Accessing 3rd element: " + data[2]);

        } 
        // Most specific exceptions FIRST
        catch (ArithmeticException | NumberFormatException e) {
            System.out.println("Specific Exception Occurred: " + e);
        } 
        // More generic exception LAST
        catch (Exception e) {
            System.out.println("General Exception Occurred: " + e);
        }

        sc.close();
    }
}
