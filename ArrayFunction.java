import java.util.Scanner;

public class ArrayFunction {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = inputArray(sc);
        displayArray(arr);
        printEvenOdd(arr);
        sumEvenOddAll(arr);
        findMaxMin(arr);
        findSecondMax(arr);
        searchElement(arr, sc);
        countOccurrences(arr, sc);

        
    }

    // Function to take input from user
    static int[] inputArray(Scanner sc) {
        System.out.print("Enter the size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    // Display the array
    static void displayArray(int[] arr) {
        System.out.println("The array elements are:");
        for (int value : arr) {
            System.out.println(value);
        }
    }

    // Print even and odd numbers
    static void printEvenOdd(int[] arr) {
        for (int value : arr) {
            if (value % 2 == 0) {
                System.out.println("Even number is: " + value);
            } else {
                System.out.println("Odd number is: " + value);
            }
        }
    }

    // Calculate and print sum of even, odd and all elements
    static void sumEvenOddAll(int[] arr) {
        int evenSum = 0, oddSum = 0, totalSum = 0;
        for (int value : arr) {
            if (value % 2 == 0) {
                evenSum += value;
            } else {
                oddSum += value;
            }
            totalSum += value;
        }
        System.out.println("Sum of even elements in array: " + evenSum);
        System.out.println("Sum of odd elements in array: " + oddSum);
        System.out.println("Sum of all elements in array: " + totalSum);
    }

    // Find and display maximum and minimum
    static void findMaxMin(int[] arr) {
        int max = arr[0], min = arr[0];
        for (int value : arr) {
            if (value > max) max = value;
            if (value < min) min = value;
        }
        System.out.println("Maximum element in the array: " + max);
        System.out.println("Minimum element in the array: " + min);
    }

    // Find second maximum element
    static void findSecondMax(int[] arr) {
        int max = arr[0];
        for (int value : arr) {
            if (value > max) {
                max = value;
            }
        }

        int secondMax = Integer.MIN_VALUE;
        for (int value : arr) {
            if (value < max && value > secondMax) {
                secondMax = value;
            }
        }

        if (secondMax == Integer.MIN_VALUE) {
            System.out.println("No second maximum element found.");
        } else {
            System.out.println("Second Maximum element in the array: " + secondMax);
        }
    }

    // Search a specific element
    static void searchElement(int[] arr, Scanner sc) {
        System.out.print("Enter the number to search: ");
        int search = sc.nextInt();
        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == search) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println(search + " is found at index: " + index);
        } else {
            System.out.println(search + " is not found in the array.");
        }
    }

    // Count occurrences and find first & last occurrence
    static void countOccurrences(int[] arr, Scanner sc) {
        System.out.print("Enter the number to find occurrences: ");
        int key = sc.nextInt();

        int count = 0, first = -1, last = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                count++;
                if (first == -1) first = i;
                last = i;
            }
        }

        if (count > 0) {
            System.out.println(key + " is found and occurs " + count + " time(s) in the array.");
            System.out.println("First occurrence at index: " + first);
            System.out.println("Last occurrence at index: " + last);
        } else {
            System.out.println(key + " not found in the array.");
        }
    }
}
