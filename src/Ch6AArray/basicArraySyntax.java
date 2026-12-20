package Ch6AArray;

import java.util.Scanner;

public class basicArraySyntax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the elements in the array: ");
        int n = sc.nextInt();
        System.out.print("Enter "+n+" elements in the array: ");
        int[] a = new int[n];
        //Input
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        //Output
        System.out.print("Array elements are ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
