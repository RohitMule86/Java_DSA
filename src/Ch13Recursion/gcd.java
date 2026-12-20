package Ch13Recursion;

import java.util.Scanner;

public class gcd {

    //Bad Method
    public static int hcf(int a, int b){ //TC = O(min(a,b))
        for (int i = Math.min(a,b); i >= 1; i--) {
            if (a%i == 0 && b%i == 0) return i;
        }
        return 1;
    }

    //Good Method
    public static int gcd(int a, int b){
        if (b%a == 0) return a;
        else return gcd(b%a,a);
    }

    public static void main(String[] args) {
        //Note: HCF(a, b) <= min(a, b)
        //Note: LCM(a, b) >= max(a ,b)
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();
        System.out.print(gcd(a,b));
    }
}
