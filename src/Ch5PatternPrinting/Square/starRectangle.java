package Ch5PatternPrinting.Square;

import java.util.Scanner;

public class starRectangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int m = sc.nextInt();
        System.out.print("Enter columns: ");
        int n = sc.nextInt();
        for (int i=0;i<m;i++){ // rows
            for (int j=0;j<n;j++){ // cols
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
