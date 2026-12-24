package Ch5PatternPrinting.CompositePatterns;

import java.util.Scanner;

public class numberBridge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i=1;i<=2*n-1;i++){
            System.out.print(i + " ");
        }
        System.out.println();
        n--;
        int nsp = 1;

        for (int i=1;i<=n;i++) { //rows
            int a = 1;
            for (int j=1;j<=n+1-i;j++){ //123
                System.out.print(a++ + " ");
            }
            for (int j=1; j<=nsp; j++) { //spaces
                System.out.print(" " + " ");
                a++; //VVIMP
            }
            nsp+=2;
            for (int j=1;j<=n+1-i;j++){ //567
                System.out.print(a++ + " ");
            }
            System.out.println();
        }
    }
}
