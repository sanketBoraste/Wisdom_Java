package Arrays_java;

import java.util.ArrayList;

public class secondSolution {
    static ArrayList<Integer> array = new ArrayList<>(){{
        add(1);add(2);add(3);add(4);add(5);
        add(6);add(7);add(8);add(9);add(10);
        add(11);add(12);add(13);add(14);add(15);
        add(16);add(17);add(18);add(19);add(20);
        add(21);add(22);add(23);add(24);add(25);
        add(26);add(27);add(28);add(29);add(30);
    }};

    public static void search(int n){
        for (int i = 0; i < array.size(); i++){
            if (array.get(i) == n){
                System.out.println("The Element is found at " + i + " location");
                break;
            }
        }
    }

    public static void secondLargestSearch() {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < array.size(); i++) {
            int num = array.get(i);
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num < largest && num > secondLargest) {
                secondLargest = num;
            }
        }
        System.out.println("Largest: " + largest);
        System.out.println("Second Largest: " + secondLargest);
    }

    public static void secondSmallestSearch() {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int i = 0; i < array.size(); i++) {
            int num = array.get(i);
            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if (num > smallest && num < secondSmallest) {
                secondSmallest = num;
            }
        }
        System.out.println("Smallest: " + smallest);
        System.out.println("Second Smallest: " + secondSmallest);
    }

    public static void countFrequency() {
        int[] arr = {1, 2, 3, 2, 4, 2, 5};
        int target = 2;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;
            }
        }
        System.out.println("Frequency: " + count);
    }

    public static void copyArray() {
        int[] arr = {10, 20, 30, 40, 50};
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        for (int i = 0; i < copy.length; i++) {
            System.out.print(copy[i] + " ");
        }
    }

    public static void mergeArrays() {
        int[] arr1 = {10, 20, 30};
        int[] arr2 = {40, 50, 60};
        int[] merged = new int[arr1.length + arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            merged[i] = arr1[i];
        }
        for (int i = 0; i < arr2.length; i++) {
            merged[arr1.length + i] = arr2[i];
        }
        for (int i = 0; i < merged.length; i++) {
            System.out.print(merged[i] + " ");
        }
    }

    public static void findDuplicates() {
        int[] arr = {1, 2, 3, 2, 4, 3, 5};
        for (int i = 0; i < arr.length; i++) {
            boolean alreadySeen = false;
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadySeen = true;
                    break;
                }
            }
            if (alreadySeen) {
                continue;
            }
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }

}
