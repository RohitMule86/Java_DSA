package Ch6AArray;

import java.util.Arrays;

public class builtInMethods {
    public static void main(String[] args) {
        int[] arr = {30,10,40,23,89,34};
        System.out.print(" * Built in methods * ");
        System.out.print("\nUnsorted: ");
        for (int i=0; i< arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        Arrays.sort(arr); //sort the array
        System.out.println();
        System.out.print("Sorted: ");
        for (int i=0; i< arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        //For each loop
        System.out.print("\nFor each: ");
        for (int x: arr){
            System.out.print(x+" ");
        }
    }
}
