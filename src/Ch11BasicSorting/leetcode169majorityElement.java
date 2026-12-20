package Ch11BasicSorting;

import java.util.Scanner;

public class leetcode169majorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int original = num;
        int rev_num = 0;
        while (num > 0) {
            rev_num = rev_num * 10 + num % 10;
            num = num / 10;
        }
        if (rev_num == original) System.out.println("It's a palindrome number.");
        else System.out.println("It's not");
    }
}
