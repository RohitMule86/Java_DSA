package Ch6AArray;

import java.util.Scanner;

public class productOfArrayElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {81,45,67};
        int product = 1;
        for (int i = 0; i < arr.length; i++) {
            product *= arr[i];
        }
        System.out.println(product);
    }
}
