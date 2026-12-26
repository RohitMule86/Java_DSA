package Ch6AArray;

import java.util.Scanner;

public class linearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements in the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the target element: ");
        int x = sc.nextInt();
        // Solution
        boolean flag = false; //flase means not found
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                flag = true; //true means found
                index = i;
                break;
            }
        }
        if (flag) System.out.println("Element found at index " + index);
        else System.out.println("Element not found");
    }
}
