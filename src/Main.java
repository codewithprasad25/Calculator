import java.util.*;

public class Main {
    public static void main(String[] args) {
        double num1, num2;
        char operator;
        double result = 0;

        Scanner sc = new Scanner(System.in);

        // Print messages before taking input
        System.out.print("Enter The First Number: ");
        num1 = sc.nextDouble();

        System.out.print("Enter The Operator (+, -, *, /, %): ");
        operator = sc.next().charAt(0);

        System.out.print("Enter The Second Number: ");
        num2 = sc.nextDouble();

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Division by zero!");
                    return;
                }
                break;
            case '%':
                result = num1 % num2;
                break;
            default:
                System.out.println("Invalid Operator!");
                return;
        }

        System.out.println("Result: " + result);
    }
}
