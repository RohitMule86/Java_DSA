package Ch1BasicsOfJava.WhileLoop;

import java.util.Scanner;

public class countDigitsOfANum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to count the digits: ");
        int n = sc.nextInt();
        int count = 0;
        while(n!=0) {
            n/=10;
            count++;
        }
        System.out.println(count);
    }
}
