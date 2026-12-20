package Ch1BasicsOfJava.WhileLoop;

import java.util.Scanner;

public class sumOfDigitsOfANum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to count the sum of its digits: ");
        int n = sc.nextInt();
        int num = n;
        int sum = 0;
        while (n!=0){
            int lastDigit = n%10; //Storing the last digit
            sum = sum + lastDigit; //Note: sum += lastdigit OR sum += n%10
            n = n/10;
        }
        System.out.print("The sum of digits of "+num+" is "+sum+".");
    }
}
