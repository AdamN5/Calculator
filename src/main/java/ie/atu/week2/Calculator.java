package ie.atu.week2;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {


        //prompt user for a second number
        //display the total to the screen
        Scanner scan1 = new Scanner(System.in);
        //please enter first number
        System.out.println("Enter first number: ");
        double num1 = scan1.nextDouble();
        System.out.println("You entered  " + num1);

        //please enter second number
        System.out.println("Enter second number: ");
        double num2 = scan1.nextDouble();
        System.out.println("You entered  " + num2);

        System.out.println("Choose an operation(add, subtract, multiply, divide): ");
        String operation = scan1.next();

        //perform the operation
        switch (operation) {
            case "add" -> {
                double sum = num1 + num2;
                System.out.println("The sum is " + sum);
            }
            case "subtract" -> {
                double sum = num1 - num2;
                System.out.println("The sum is " + sum);
            }
            case "multiply" -> {
                double sum = num1 * num2;
                System.out.println("The sum is " + sum);
            }
            case "divide" -> {
                if (num2 == 0)
                {
                    System.out.println("Cannot divide by zero");
                }
                else
                {
                    double sum = num1 / num2;
                    System.out.println("The sum is " + sum);
                }
            }
            default ->
                System.out.println("Invalid operation");
        }
    }
}
