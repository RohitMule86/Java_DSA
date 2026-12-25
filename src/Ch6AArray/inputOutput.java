package Ch6AArray;

import java.util.Scanner;

public class inputOutput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        // Input elements
        System.out.println("Enter array elements: ");
        for (int i = 0; i <= n-1; i++) {
            arr[i] = sc.nextInt();
        }
        // Output
        for (int i = 0; i <= n-1; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
