package Arrays_java;

import java.util.Scanner;

public class Solution {
    static Scanner sc = new Scanner(System.in);
    static int result[] = new int[10];
    public static void Printer(){
        System.out.println("Enter the element of Array");
        for (int i = 0; i < 10; i++) result[i] = sc.nextInt();
        System.out.println("The Array are");
        for (int i = 0; i < 10; i++) System.out.println(result[i]);
    }

    public static void sumOfArray(){
        int sum = 0;
        for (int i = 0; i < 10; i++) sum += result[i];
        System.out.println("The Sum of the Array is: " + sum);
    }

    public static void avgOfArray(){
        int sum = 0;
        for (int i = 0; i < 10; i++) sum += result[i];
        double avg = (sum/result.length);
        System.out.println("The Average of the Array is: " + avg);
    }

    public static void largestElement(){
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < 10; i++){
            if (result[i] > largest) largest = result[i];
        }
        System.out.println("The Largest Element is: " + largest);
    }

    public static void smallestElement(){
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < 10; i++){
            if (result[i] < smallest) smallest = result[i];
        }
        System.out.println("The Largest Element is: " + smallest);
    }

    public static void oddEvenCounter(){
        int oddCount = 0;
        int evenCount = 0;
        for (int i = 0; i < 10; i++){
            if (result[i]  % 2 == 0) evenCount++;
            else oddCount++;
        }
        System.out.println("The number of odd  Element is: "+oddCount);
        System.out.println("The Number of even  Element is: "+evenCount);
    }

    public static void counterOfNumbers(){
        int posCount = 0 , negCount = 0 , count = 0;
        for (int i = 0; i < 10; i++){
            if (result[i] == 0) count++;
            else if (result[i] > 0) posCount++;
            else negCount++;
        }
        System.out.println("The Number of pos  Element is: "+posCount);
        System.out.println("The Number of neg  Element is: "+negCount);
        System.out.println("The Number of zero Element is: "+count);
    }

    public static void reverseArray(){
        int [] array = new int[10];
        int index = 0;
        for (int i = result.length-1; i >= 0; i--) {
            array[index] = result[i];
            index++;
        }
        System.out.println("The Reversed Array is");
        for (int i = 0; i < 10; i++){
            System.out.println(array[i]);
        }
    }
}
