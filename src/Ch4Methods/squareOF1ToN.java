package Ch4Methods;
import java.util.Scanner;
public class squareOF1ToN
{
    // Method to calculate the sum of two numbers
    public static int calculateSum(int a, int b)
    {
        int sum = a + b;
        return sum;
    }
    // Method to print squares of the first n natural numbers
    public void printSquares(int n)
    {
        for (int i = 1; i <= n; i++)
        {
            System.out.println("Square of " + i + " is: " + (i * i));
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        squareOF1ToN obj = new squareOF1ToN();
        System.out.println("Enter first number: ");
        int a = sc.nextInt();
        System.out.println("Enter second number: ");
        int b = sc.nextInt();
        // Call the calculateSum method
        int sum = obj.calculateSum(a, b);
        System.out.println("Sum of the two numbers is: " + sum);
        // Ask for the value of n
        System.out.println("Enter the value of n to print squares: ");
        int n = sc.nextInt();
        // Call the printSquares method
        obj.printSquares(n);
    }
}
