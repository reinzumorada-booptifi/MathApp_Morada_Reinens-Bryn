/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mathapp;
import java.util.Scanner;
/**
 *
 * @author jenniferobach
 */
public class MathApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char again;
        
        System.out.println("======================================");
        System.out.println("          WELCOME TO MATH APP         ");
        System.out.println("======================================");

        do {
            System.out.println("\n======== Choose a computation: ========");
            System.out.println("1: (============ Addition ============)");
            System.out.println("2: (=========== Subtraction ==========)");
            System.out.println("3: (========= Multiplication =========)");
            System.out.println("4: (============ Division ============)");
            System.out.println("5: (=== Solving a Linear Equation ===)");
            System.out.println("6: (======== Calculating Area =======)");
            System.out.println("7: (====== Pythagorean Theorem ======)");
            System.out.println("8: (===== Finding a Square Root =====)");
            System.out.print("\nEnter your choice (1-8): ");

            int choice = input.nextInt();
            double num1, num2, result;

            switch (choice) {
                case 1: // Addition
                    System.out.print("Enter first number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = input.nextDouble();
                    result = num1 + num2;
                    System.out.println("Result: " + result);
                    break;

                case 2: // Subtraction
                    System.out.print("Enter first number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = input.nextDouble();
                    result = num1 - num2;
                    System.out.println("Result: " + result);
                    break;

                case 3: // Multiplication
                    System.out.print("Enter first number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = input.nextDouble();
                    result = num1 * num2;
                    System.out.println("Result: " + result);
                    break;

                case 4: // Division
                    System.out.print("Enter dividend: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter divisor: ");
                    num2 = input.nextDouble();
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Result: " + result);
                    } else {
                        System.out.println("Error: Division by zero is not allowed.");
                    }
                    break;

                case 5: // Solving a Linear Equation ax + b = 0
                    System.out.print("Enter value of a: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter value of b: ");
                    num2 = input.nextDouble();
                    if (num1 != 0) {
                        result = -num2 / num1;
                        System.out.println("Solution: x = " + result);
                    } else {
                        System.out.println("Error: 'a' cannot be zero in a linear equation.");
                    }
                    break;

                case 6: // Calculating Area of Circle
                    System.out.print("Enter radius: ");
                    num1 = input.nextDouble();
                    if (num1 >= 0) {
                        result = Math.PI * num1 * num1;
                        System.out.println("Area of Circle: " + result);
                    } else {
                        System.out.println("Error: Radius cannot be negative.");
                    }
                    break;

                case 7: // Pythagorean Theorem
                    System.out.print("Enter side a: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter side b: ");
                    num2 = input.nextDouble();
                    if (num1 >= 0 && num2 >= 0) {
                        result = Math.sqrt((num1 * num1) + (num2 * num2));
                        System.out.println("Hypotenuse (c): " + result);
                    } else {
                        System.out.println("Error: Sides cannot be negative.");
                    }
                    break;

                case 8: // Finding Square Root
                    System.out.print("Enter number: ");
                    num1 = input.nextDouble();
                    if (num1 >= 0) {
                        result = Math.sqrt(num1);
                        System.out.println("Square Root: " + result);
                    } else {
                        System.out.println("Error: Cannot compute square root of a negative number.");
                    }
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 8.");
                    break;
            }

            System.out.print("\nDo you want to perform another computation? (Y/N): ");
            again = input.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("\n======================================");
        System.out.println("Thank you for using Math App!");
        System.out.println("======================================");

        input.close();
    }
}