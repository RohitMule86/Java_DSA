package Ch5PatternPrinting.Square;

import java.util.Scanner;

public class starSquare {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        for (int i=0;i<n;i++){ // rows
            for (int j=0;j<n;j++){ // cols
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
