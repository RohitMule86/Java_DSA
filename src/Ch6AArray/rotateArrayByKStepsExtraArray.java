package Ch6AArray;

import java.util.Arrays;
import java.util.Scanner;

public class rotateArrayByKStepsExtraArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter "+n+" elements in the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter k steps to rotate array: ");
        int k = sc.nextInt();
        k = k%n;
        int[] reverse = new int[n];
        for(int i=n-k;i>n-k;i--){
            reverse[i] = arr[i];
        }
        for (int i=0;i<n-k;i++){
            reverse[i] = arr[i];
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(reverse));
        sc.close();
    }
}
