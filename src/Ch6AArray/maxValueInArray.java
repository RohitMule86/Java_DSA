package Ch6AArray;
import java.util.Scanner;
public class maxValueInArray {
    public static void main(String[] args) {
        // Q. Find max val in arr
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements in an array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Maximum value %d in the array: " + max);
        sc.close();
    }
}
