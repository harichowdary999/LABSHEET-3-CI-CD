import java.util.Scanner; // Import the Scanner class to read user input

public class BasicCalculator {
    public static void main(String[] args) {
        double num1, num2, result;
        Scanner scanner = new Scanner(System.in); // Create a Scanner object

        System.out.println("Enter the first number:");
        num1 = scanner.nextDouble(); // Read the first number from the user

        System.out.println("Enter the operator (+, -, *, /):");
        char operator = scanner.next().charAt(0); // Read the operator character

        System.out.println("Enter the second number:");
        num2 = scanner.nextDouble(); // Read the second number

        // Use a switch statement to perform the selected operation
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println(num1 + " + " + num2 + " = " + result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println(num1 + " - " + num2 + " = " + result);
                break;
            case '*':
                result = num1 * num2;
                System.out.println(num1 + " * " + num2 + " = " + result);
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error! Division by zero is not allowed."); // Handle division by zero
                    return; // Exit the program or method
                }
                result = num1 / num2;
                System.out.println(num1 + " / " + num2 + " = " + result);
                break;
            default:
                System.out.println("Invalid operator please type . Please use +, -, *, or /."); // Handle invalid input
                break;
        }

        scanner.close(); // Close the scanner object
    }
}
