package Ch13Recursion;

import java.util.Scanner;

public class print1ToNExtraParameter {

    public static void onetoN(int x, int n){
        if (x>n) return; //base
        System.out.print(x+" "); //work
        onetoN(x+1,n); //call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        onetoN(1,n);
    }
}
