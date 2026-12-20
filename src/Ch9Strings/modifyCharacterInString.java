package Ch9Strings;
import java.util.Scanner;
public class modifyCharacterInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "hello";
        //hello -> heylo
        //Suppose 2nd index change to y
        s = s.substring(0,2) + 'y' + s.substring(3);
        System.out.println(s);
    }
}
