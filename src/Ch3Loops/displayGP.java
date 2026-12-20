package Ch3Loops;
import java.util.Scanner;
public class displayGP
{
    public static void main(String[] args)
    {
        //to display GP 1,2,4,8,16,32,...N
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int a = 1;
        for(int i=1; i<=n; i++)
        {
            System.out.print(a + " ");
            a *= 2;
        }
        //executed successfully
    }
}
