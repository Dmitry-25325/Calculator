import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            double num1 = 0, num2 = 0;


            while (true) {
                System.out.print("Enter First Number: ");
                if (input.hasNextDouble()) {
                    num1 = input.nextDouble();
                    break;
                } else {
                    System.out.println("Dolbaeb");
                    input.next();
                }
            }


            System.out.print("Enter operation (+, -, *, /, x): ");
            String opStr = input.next();
            if (opStr.length() == 0) continue;

            char operation = opStr.charAt(0);

            if (operation == 'x' || operation == 'X') {
                System.out.println("Exiting calculator...");
                break;
            }


            while (true) {
                System.out.print("Enter Second Number: ");
                if (input.hasNextDouble()) {
                    num2 = input.nextDouble();
                    break;
                } else {
                    System.out.println("Dolbaeb");
                    input.next();
                }
            }

            double result = 0;
            boolean validOperation = true;

            switch (operation) {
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
                    if (num2 == 0) {
                        System.out.println("Dolbaeb");
                        validOperation = false;
                        break;
                    }
                    result = num1 / num2;
                    break;
                default:
                    System.out.println("Dolbaeb");
                    validOperation = false;
            }

            if (validOperation) {
                System.out.println("Result: " + result);
            }
        }

        input.close();
    }
}
