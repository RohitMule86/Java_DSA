package Ch13Recursion;

import java.util.Scanner;

public class powerLinearLogarithmicTC {

    public static int pow(int a,int b){ //TC = O(b)
        if (a==b && b==0){
            System.out.println("Not defined");
            return -1;
        }
        if (b == 0) return 1;
        return a * pow(a,b-1);
    }

    public static int powlog(int a,int b){ //TC = O(log b)
        if (b == 0) return 1;
        int ans = powlog(a,b/2); //we can't call same method 2 times (Overlapping call)
        if (b%2==0) return ans * ans;
        else return ans * ans  * a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        int a = sc.nextInt();
        System.out.print("Enter power: ");
        int b = sc.nextInt();
        System.out.println(a+" ^ "+b+" = "+powlog(a,b));
    }
}
