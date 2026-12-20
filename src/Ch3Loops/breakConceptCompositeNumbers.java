package Ch3Loops;
import java.util.Scanner;
public class breakConceptCompositeNumbers
{
    public static void main(String[] args)
    {
        // to check whether the given number is composite or not
        // concept used is "BREAK"
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        boolean isComposite = false;
        for(int i = 2; i <= n-1; i++)
        {
            if(n % i == 0)
            {
                isComposite = true;
                System.out.println("It's a composite number.");
                break;
            }
        }
        if (!isComposite)
        {
            System.out.println("It's not a composite number.");
        }
    }
}
