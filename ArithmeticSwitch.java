import java.util.Scanner;

public class ArithmeticSwitch {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        double result = 0;
        boolean valid = true;

        // using switch to perform operation
        switch (op) {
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
                if (num2 == 0)
                    System.out.println("Error: Division by zero not allowed!");
                else
                    result = num1 / num2;
                break;
            default:
                System.out.println("Invalid operator!");
                valid = false;
        }

        if (valid && !(op == '/' && num2 == 0))
            System.out.println("Result = " + result);

        sc.close();
    }
}
