package Ch9Strings;
import java.util.Scanner;
public class plusOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "abc";
        String t = "pqr";
        s += t; //s = abcpqr
        s = 10 + s; //s = 10abcpqr
        System.out.println("abc"+10+20); //abc1020
        System.out.println(10+20); //10+20 = 30, Ans = 30
        System.out.println(10+20+"abc"); //This question is based on hirarchiey of operators
        System.out.println(s);
        System.out.println("Hi i am "+10);
    }
}
