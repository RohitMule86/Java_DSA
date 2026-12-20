package Ch3Loops;
import java.util.Scanner;
public class oddNum1toN
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N: ");
        int n = sc.nextInt();
        //Method 1:
//        for(int i=1; i<=n; i++)
//        {
//            if(i%2 != 0) System.out.println(i+ " ");
//        }
        //Method 2: by using continue
        for(int i=1; i<=n; i++)
        {
            if(i%2 == 0) continue; //by using continue we can skip the even numbers
            {
                System.out.println(i+ " ");
            }
        }
    }
}
