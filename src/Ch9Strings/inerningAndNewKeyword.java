package Ch9Strings;

import java.util.Scanner;

public class inerningAndNewKeyword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "Raghav";
        String q = "Raghav"; //Due to interning same space is used
        //Color of q will become faded if already it is present in memeory somehwere
        //Raghav -> Madhav
        //s.charAt(0) = 'M'; Error
        //s.charAt(2) = 'd'; Error
        //s = "Madhav";
        System.out.println(s); //We can directly change whole string but not a single character


        String t = new String("Raghav"); //Separate memory location has been taken
        //By interning, lot problems has to face
    }
}
