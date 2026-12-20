package Ch6AArray;
import java.util.Scanner;
public class secondLargestEleInArray {
    public static void main(String[] args) {
        //2nd largest element in array
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of array elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements in array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // Logic:
        int max = Integer.MIN_VALUE;
        int second_max = Integer.MIN_VALUE;
        // Finding the largest element
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        // Finding the second largest element
        for (int i = 0; i < n; i++) {
            if (arr[i] > second_max && arr[i] < max) {
                second_max = arr[i];
            }
        }
        System.out.println("Largest element: " + max);
        System.out.println("Second largest element: " + second_max);
    }
}
