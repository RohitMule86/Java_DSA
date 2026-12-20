package Ch3Loops;
import java.util.Scanner;
public class simplePrimeNum
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        if(n==1)
        {
            System.out.println("It's neither prime not a composite number.");
        }
        int x = 0; // 0 means; it's a prime num (let's say)
        for(int i=2; i<=n-1; i++)
        {
            if (n%i == 0)
            {
                System.out.println("It's a composite number.");
                x = 1; // 1 means; it's a composite num
                break;
            }
            else if (x==0)
            {
                System.out.println("It's a prime number.");
                break;
            }
//            (x == 0)
//            {
//                System.out.println("It's a prime number.");
//                break;
//            }
        }
    }
}
