package Ch6AArray;

import java.util.Arrays;
import java.util.Scanner;

public class deepCopyOfArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size for array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter "+n+" elements in the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("You entered this elements: ");
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        //Copy of array
        System.out.print("Copy of array: ");
        int[] copyOfA = arr; //Shallow copy
        for(int ele: copyOfA){
            System.out.print(ele+" ");
        }
        System.out.println();

        //Deep copy
        //Method 1
        System.out.println("Deep copy of Array: ");
        int[] brr = Arrays.copyOf(arr, arr.length);
        brr[0] = 70;
        System.out.println(arr[0]);

        //Deep copy
        //Method 2
        int[] crr = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            crr[i] = arr[i];
        }
        crr[0] = 100;
        System.out.println(arr[0]);
        sc.close();
    }
}
