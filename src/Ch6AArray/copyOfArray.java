package Ch6AArray;

import java.util.Scanner;

public class copyOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size for array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter "+n+" elements in the array: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("You entered this elements: ");
        for(int ele: a){
            System.out.print(ele+" ");
        }
        System.out.println();
        //Copy of array
        int[] copyOfA = a; //Shallow copy
        for(int ele: copyOfA){
            System.out.print(ele+" ");
        }
        sc.close();
    }
}
