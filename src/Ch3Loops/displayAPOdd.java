package Ch3Loops;
import java.util.Scanner;
public class displayAPOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //print 1,3,5,7...n AP
        System.out.print("Enter the terms you want to print: ");
        int n = sc.nextInt();
        int nth_term = 2*n-1;
        System.out.println("The "+n+"th term of the arithmetic progression is "+nth_term+".");
        System.out.print("The arithmetic progression upto "+n+"th terms: ");
        for(int i=1; i<=n; i++) {
            System.out.print(2*i-1 + " ");
        }
    }
}
