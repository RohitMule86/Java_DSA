package Ch4Methods;

import java.util.Scanner;

public class asgnQue4CountDigitsOfNumber {

    public static int countTheNumberOfDigits(int n){
        int count = 0;
        while (n != 0){
            n /= 10; // n = n/10
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        //Q.4. Write a method to count the number of digits in a number and then print the square of this number.
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to count the number of digits in a number: ");
        int num = sc.nextInt();
        int result = countTheNumberOfDigits(num);
        System.out.print("The number of digits for "+num+" is "+result);
        sc.close(); //To avoid resource leak
    }
}
