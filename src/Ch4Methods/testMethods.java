package Ch4Methods;
import java.util.Scanner;
public class testMethods {
    public static int sum(int N1, int N2){
        return N1 + N2;
    }
    public static int sub(int N1, int N2){
        return N1 - N2;
    }
    public static int mul(int N1, int N2){
        return N1 * N2;
    }
    public static int div(int N1, int N2){
        return N1 / N2;
    }
    //MAIN FUNCTION
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N1: ");
        int n1 = sc.nextInt();
        System.out.print("Enter N2: ");
        int n2 = sc.nextInt();
        int add = sum(n1, n2);
        int subtract = sub(n1,n2);
        int pro = mul(n1,n2);
        int divi = div(n1,n2);
        System.out.println("Sum: "+add);
        System.out.println("Sub: "+subtract);
        System.out.println("Mul: "+pro);
        System.out.println("Div: "+divi);
    }
}
