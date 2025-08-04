import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

         while(true) {
            System.out.print("Enter First Number: ");
            double num1 = input.nextDouble();

            System.out.print("Enter operation (+, -, *, /, x): ");
            char operation = input.next().charAt(0);

            if(operation == 'x') {
                return;
            }

            System.out.print("Enter Second Number: ");
            double num2 = input.nextDouble();

            double result = 0;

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
                        continue;
                    }
                    result = num1 / num2;
                    break;
                default:
                    System.out.println("Dolbaeb");
            }

            System.out.println("Result: " + result);
        }
    }
}
