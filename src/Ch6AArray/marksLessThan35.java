package Ch6AArray;

import java.util.Scanner;

public class marksLessThan35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter marks in "+n+" subjects: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("You enetered following: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]+" ");
        }
        System.out.println();
        //Logic
        for (int i = 0; i < n; i++) {
            if (a[i] < 35){
                System.out.println(i);
            }
        }
    }
}
