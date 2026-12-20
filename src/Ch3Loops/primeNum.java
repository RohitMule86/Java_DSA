package Ch3Loops;
import java.util.Scanner;
public class primeNum
{
    public static void main(String[] args)
    {
        // Definition of prime num: A whole number that is divisible only by 1 and itself is called a prime number.
        // Program to check if a number is prime or not using a condition
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n <= 1)
        {
            System.out.println("It's neither a prime nor a composite number.");
        }
        else
        {
            boolean isPrime = true;
            for (int i = 2; i <= n / 2; i++)
            {
                if (n % i == 0)
                {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime)
            {
                System.out.println("It's a prime number.");
            }
            else
            {
                System.out.println("It's a composite number.");
            }
        }
    }
}
