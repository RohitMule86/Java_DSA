package Ch5PatternPrinting.CompositePatterns;

import java.util.Scanner;

public class starDiamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        // Part 1 of StarDiamond (Upper Pyramid)
        int nsp = n-1;
        int nst = 1;
        for (int i=1;i<=n;i++){ //rows
            for (int j=1; j<=nsp;j++){ // Spaces
                System.out.print(" " + " ");
            }
            for (int j=1;j<=nst;j++){ // Stars
                System.out.print("*" + " ");
            }
            nsp--;
            nst += 2;
            System.out.println();
        }

        // Part 2 of StarDiamond (Lower Pyramid - Horizontally Flipped)
        nsp = 1;
        nst = nst - 4;
        for (int i=1;i<=n-1;i++){ //rows
            for (int j=1; j<=nsp;j++){ // Spaces
                System.out.print(" " + " ");
            }
            for (int j=1;j<=nst;j++){ // Stars
                System.out.print("*" + " ");
            }
            nsp++;
            nst -= 2;
            System.out.println();
        }
    }
}
