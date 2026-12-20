package Ch6AArray;

import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size for array: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter "+n+" elements in the array: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Enter target element to find doublet: ");
        int target = sc.nextInt();

        //Doublet logic
        for (int i = 0; i < n; i++) {
            boolean flag = false;
            for (int j = i+1; j < n; j++) {
                if (a[i] + a[j] == target){
                    System.out.println("i=" +a[i]+ "," + " j=" +a[j]);
                    flag = true;
                    break;
                }
            }
            if (flag == true) break;
        }
    }
}
