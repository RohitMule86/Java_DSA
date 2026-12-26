package Ch6AArray;

import java.util.Scanner;

public class rollNoLessThan35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {81,45,67,100,12,34,56,24};
        int n = arr.length;
        System.out.print("Failed Roll Numbers: ");
        for (int i = 0; i < n; i++) {
            if (arr[i] < 35){
                System.out.print(i+ " ");
            }
        }
    }
}
