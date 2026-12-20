package Ch9Strings;

import java.util.Scanner;

public class equals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "abcxyz";
        String t = "abc";
        t = t+"xyz";
        System.out.println(s);
        System.out.println(t);
        System.out.println(s == t);
    }
}
