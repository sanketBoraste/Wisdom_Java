package Conditional_Statement;

import java.util.Scanner;

public class SolutionIntermidiate {
    public static void FindGreatest(int n1, int n2, int n3){
        if (n1 > n2 && n1 > n3) System.out.println(n1+"is greater");
        else if (n2 > n3) System.out.println(n2+"is greater");
        else System.out.println(n3+"is greater");
    }

    public static void checkGrade(int marks){
        if (marks >= 85) System.out.println("A Grade");
        else if (marks >= 70) System.out.println("B Grade");
        else if (marks >= 60) System.out.println("C Grade");
        else System.out.println("D Grade");
    }

    public static void checkCharacte(char Character){
        if (Character == 'A' ||Character == 'E' ||Character == 'I' ||Character == 'O' ||Character == 'U' ||
                Character == 'a' ||Character == 'e' ||Character == 'i' ||Character == 'o' ||Character == 'u' )
            System.out.println(Character+"Is Vowel");
        else System.out.println(Character+"Is Constant");
    }

    public static void checkNumberDivisiblebyBoth5_11(int number){
        if (number % 11 == 0 && number % 5 == 0) System.out.println(number+"is Divisible by Both 5 amd 11");
        else System.out.println(number+"is not Divisible by Both 5 amd 11");
    }

    public static void checkEligibiltyofLoan(int age, int salary){
        if(salary >= 40_000 && age >= 22) System.out.println(age+"is Eligible");
        else System.out.println(age+"is not Eligible");
    }

    public static void calculator(){
        while(true){
            System.out.print("Enter operation");
            System.out.println("1.Addition\n2.Subtraction\n3.Multiplication\n4.Division");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();

            switch (choice){
                case 1:
                    int sum = num1 + num2;
                    System.out.println(sum);
                    break;
                case 2:
                    int sub = num1 - num2;
                    System.out.println(sub);
                    break;
                case 4:
                    int div = num1 / num2;
                    System.out.println(div);
                    break;
                case 3:
                    int mul = num1 * num2;
                    System.out.println(mul);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void checkDaysInMonth(int month) {
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                System.out.println("31 Days");
                break;
            case 4, 6, 9, 11:
                System.out.println("30 Days");
                break;
            case 2:
                System.out.println("28 Days");
                break;
            default:
                System.out.println("Invalid Month");
        }
    }


    // 14. Accept electricity units and display consumption category
    public static void checkElectricityConsumption(int units) {
        if (units < 0) System.out.println("Invalid Units");
        else if (units <= 100) System.out.println("Low Consumption");
        else if (units <= 300) System.out.println("Medium Consumption");
        else if (units <= 500) System.out.println("High Consumption");
        else System.out.println("Very High Consumption");
    }



    public static void validateLogin(String username, String password) {
        if (username.equals("admin") && password.equals("admin123")) System.out.println("Login Successful");
        else System.out.println("Invalid Username or Password");
    }

}
