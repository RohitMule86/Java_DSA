package Ch9Strings;

import java.util.Scanner;

public class indexOf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "Raghav Garg";
        System.out.println(s.indexOf('z')); //Error: Not present in the string
        System.out.println(s.indexOf('a')); //Gives first index
        System.out.println(s.lastIndexOf('h')); //Gives the last index if it present multiple times or even not present

        //compareTo() is used to compare 2 given strings lexographically
        //Q. abc def aab aet
        //Ans. aab, abc, aet, def

        String a = "abc";
        String b  = "dbc";
        System.out.println(a.compareTo(b));
    }
}
