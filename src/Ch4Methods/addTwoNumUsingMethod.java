package Ch4Methods;

import java.util.Scanner;

public class addTwoNumUsingMethod {

    public static int add(int n1, int n2){
        return n1+n2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();
        int result = add(num1, num2); // Call the addition method and store the result
        System.out.println("The sum is " + result);
    }
}

