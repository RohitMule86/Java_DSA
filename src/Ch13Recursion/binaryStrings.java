package Ch13Recursion;

import java.util.Scanner;

public class binaryStrings {

    public static void printStrings(String s, int n){
        int m = s.length();
        if (m==n){
            System.out.println(s);
            return;
        }
        if (m == 0 || s.charAt(m-1) == '0'){ //Call both
            printStrings(s+0,n);
            printStrings(s+1,n);
        } else printStrings(s+0,n);
    }

    public static void main(String[] args) {
        //Generate all binary strings of length n without consecutive 1’s
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        printStrings("",n);
    }
}
