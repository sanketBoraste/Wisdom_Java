package Loop_iteration;

public class loop_iteration {

    // 1. Check Even or Odd
    public static void checkEvenOdd(int number) {
        if (number % 2 == 0)
            System.out.println("Even Number");
        else
            System.out.println("Odd Number");
    }

    public static void printTable(int number) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }

    public static void sumOfNumbers(int number) {
        if (number < 1) {
            System.out.println("Invalid Number");
            return;
        }
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            sum += i;
        }
        System.out.println("Sum: " + sum);
    }

    public static void checkGrade(int marks) {
        if (marks < 0 || marks > 100)
            System.out.println("Invalid Marks");
        else if (marks >= 85)
            System.out.println("A Grade");
        else if (marks >= 70)
            System.out.println("B Grade");
        else if (marks >= 60)
            System.out.println("C Grade");
        else
            System.out.println("D Grade");
    }

    public static void greetingMethod(int hour) {
        if (hour < 0 || hour > 23)
            System.out.println("Invalid Hour");
        else if (hour < 12)
            System.out.println("Good Morning");
        else if (hour < 17)
            System.out.println("Good Afternoon");
        else if (hour < 21)
            System.out.println("Good Evening");
        else
            System.out.println("Good Night");
    }

    public static void calculator(int num1, int num2, char operator) {
        switch (operator) {
            case '+':
                System.out.println("Addition: " + (num1 + num2));
                break;

            case '-':
                System.out.println("Subtraction: " + (num1 - num2));
                break;

            case '*':
                System.out.println("Multiplication: " + (num1 * num2));
                break;

            case '/':
                if (num2 != 0)
                    System.out.println("Division: " + ((double) num1 / num2));
                else
                    System.out.println("Cannot Divide by Zero");
                break;

            default:
                System.out.println("Invalid Operator");
        }
    }

    public static void main(String[] args) {

        // 1. Even / Odd
        checkEvenOdd(10);
        checkEvenOdd(7);

        // 2. Multiplication Table
        printTable(5);

        // 3. Sum of Numbers
        sumOfNumbers(10);

        // 4. Grade System
        checkGrade(85);
        checkGrade(65);

        // 5. Greeting
        greetingMethod(9);
        greetingMethod(15);
        greetingMethod(19);
        greetingMethod(22);

        // 6. Calculator
        calculator(20, 10, '+');
        calculator(20, 10, '-');
        calculator(20, 10, '*');
        calculator(20, 10, '/');
    }
}
