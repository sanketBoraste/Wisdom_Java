package Arrays_java;

import java.util.Arrays;

public class SolutionHard {
    public static void ascendingSort() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void descendingSort() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void commonElements() {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};
        for (int i = 0; i < arr1.length; i++) {
            boolean alreadyPrinted = false;
            for (int k = 0; k < i; k++) {
                if (arr1[i] == arr1[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }
            if (alreadyPrinted) {
                continue;
            }
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                    break;
                }
            }
        }
        System.out.println();
    }

    public static void moveZerosToEnd() {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void rotateLeft() {
        int[] arr = {1, 2, 3, 4, 5};
        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
        System.out.println(Arrays.toString(arr));
    }

    public static void rotateRight() {
        int[] arr = {1, 2, 3, 4, 5};
        int last = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = last;
        System.out.println(Arrays.toString(arr));
    }


    public static void missingNumber() {
        int[] arr = {1, 2, 3, 5, 6};
        int n = arr.length + 1;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }
        int missing = expectedSum - actualSum;
        System.out.println("Missing number: " + missing);
    }

    public static void findPairs() {
        int[] arr = {2, 4, 3, 5, 7, 8, 1};
        int target = 9;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(
                            "(" + arr[i] + ", " + arr[j] + ")"
                    );
                }
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("17. Ascending Sort:");
        ascendingSort();

        System.out.println("\n18. Descending Sort:");
        descendingSort();

        System.out.println("\n19. Common Elements:");
        commonElements();

        System.out.println("\n20. Move Zeros to End:");
        moveZerosToEnd();

        System.out.println("\n21. Rotate Left:");
        rotateLeft();

        System.out.println("\n22. Rotate Right:");
        rotateRight();

        System.out.println("\n23. Missing Number:");
        missingNumber();

        System.out.println("\n24. Pairs with Target Sum:");
        findPairs();
    }
}