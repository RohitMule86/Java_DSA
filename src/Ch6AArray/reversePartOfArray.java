package Ch6AArray;

import java.util.Arrays;
import java.util.Scanner;

public class reversePartOfArray {

    // Function to reverse part of an array from index start to end
    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            // Swap elements
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter "+n+" elements in the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter start index: ");
        int start = sc.nextInt();
        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        System.out.println("Original array: " + Arrays.toString(arr));

        reverse(arr, start, end);

        System.out.println("Array after reversing from index " + start + " to " + end + ":");
        System.out.println(Arrays.toString(arr));
    }
}
