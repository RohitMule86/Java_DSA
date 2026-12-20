package Ch13Recursion;

public class testRecursion {

    public static void print(int i,int[] a){
        if (i== a.length) return;
        System.out.print(a[i]+" ");
        print(i+1,a);
    }

    public static void main(String[] args) {
        int[] a = {10,20,30,40,50,60,70};
        print(0,a);
    }
}
