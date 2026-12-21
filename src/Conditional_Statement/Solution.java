package Conditional_Statement;


public class Solution {
    public static void checkNumber(int n) {
        if(n == 0) System.out.println("There is no number");
        else if(n > 0) System.out.println("The Number is positive");
        else System.out.println("The Number is negative");
    }

    public static void EvenorOdd(int n){
        if(n % 2 == 0) System.out.println("The number is even");
        else System.out.println("The number is odd");
    }

    public static void greater(int num1 , int num2){
        if (num1 >= num2) System.out.println("Num1 is greater");
        else System.out.println("Num2 is greater");
    }

    public static void CheckVotingEligibilty(int age){
        if (age >= 18) System.out.println("You are Eligible for voting!!");
        else System.out.println("You are Not Eligible for voting!!");
    }
    public static void CheckPassorFail(int Marks){
        if (Marks >= 40) System.out.println("You are Pass");
        else System.out.println("You are Failll!!");
    }

    public static void CheckLeapYear(int year){
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) System.out.println("Leap year");
        else System.out.println("Not Leap year");
    }

}
