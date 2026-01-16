import java.util.Scanner;

public class CalculatorApp {

    // Static variable (shared across all objects)
    static String appName = "Console Calculator";

    // Instance variable (belongs to an object)
    int instanceCounter = 0;

    public static void main(String[] args) {

        // Local variable (exists only inside main method)
        int localExecutionCount = 1;

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to " + appName);
        System.out.println("--------------------------------");

        // Primitive Data Types Declaration with Memory Usage
        byte b = 10;          // 1 byte
        short s = 1000;       // 2 bytes
        int i = 100000;       // 4 bytes
        long l = 100000000L;  // 8 bytes
        float f = 10.5f;      // 4 bytes
        double d = 99.99;     // 8 bytes
        char c = 'A';         // 2 bytes
        boolean bool = true;  // 1 bit (JVM dependent)

        System.out.println("\nPrimitive Data Types Example:");
        System.out.println("byte: " + b + ", short: " + s + ", int: " + i);
        System.out.println("long: " + l + ", float: " + f + ", double: " + d);
        System.out.println("char: " + c + ", boolean: " + bool);

        // Taking user input
        System.out.print("\nEnter first number: ");
        if (!sc.hasNextDouble()) {
            System.out.println("Invalid input! Please enter a number.");
            return;
        }
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        if (!sc.hasNextDouble()) {
            System.out.println("Invalid input! Please enter a number.");
            return;
        }
        double num2 = sc.nextDouble();

        // Arithmetic operations
        double sum = num1 + num2;
        double diff = num1 - num2;
        double prod = num1 * num2;

        // Division with validation
        if (num2 == 0) {
            System.out.println("Division by zero is not allowed.");
        } else {
            double div = num1 / num2;
            System.out.printf("Division: %.2f%n", div);
        }

        // Formatted output
        System.out.printf("Sum: %.2f%n", sum);
        System.out.printf("Difference: %.2f%n", diff);
        System.out.printf("Product: %.2f%n", prod);

        // Type Casting
        int castedInt = (int) num1; // Explicit casting (double → int)
        double autoCast = i;        // Implicit casting (int → double)

        System.out.println("\nType Casting Example:");
        System.out.println("Double to Int (Explicit): " + castedInt);
        System.out.println("Int to Double (Implicit): " + autoCast);

        sc.close();
    }
}
