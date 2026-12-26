package Ch6AArray;

import java.util.Scanner;

public class sumOfArrayElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {81,45,67,100,12,34,56,24};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("Sum is " +sum);
    }
}
