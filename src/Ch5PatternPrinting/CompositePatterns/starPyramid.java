package Ch5PatternPrinting.CompositePatterns;

import java.util.Scanner;

public class starPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        // Method 1
        for (int i=1;i<=n;i++){
            for (int j=1; j<=n-i;j++){ // Spaces
                System.out.print(" " + " ");
            }
            for (int j=1;j<=2*i-1;j++){ // Stars
                System.out.print("*" + " ");
            }
            System.out.println();
        }

        //Method 2 in starPyramidM2

    }
}
