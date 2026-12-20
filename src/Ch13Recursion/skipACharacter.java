package Ch13Recursion;

public class skipACharacter {
    public static void skip(int i, String s, String ans){
        if (i==s.length()) {
            System.out.print(ans);
            return;
        }
        if (s.charAt(i)!='a') ans += s.charAt(i);
        skip(i+1,s,ans);
        //OR this can be also written as follows
//        if (s.charAt(i)!='a') skip(i+1,s,ans+s.charAt(i));
//        else skip(i+1,s,ans);
    }
    public static void main(String[] args) {
        String s = "Raghav";
        skip(0,s,"");
    }
}
