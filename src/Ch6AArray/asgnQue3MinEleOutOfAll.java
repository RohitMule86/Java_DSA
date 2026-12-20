package Ch6AArray;

public class asgnQue3MinEleOutOfAll {
    public static void main(String[] args) {
        //Q.3. Find the minimum element in the given Array.
        int[] arr = {-1,0,10,20,30,40,50,60,70,80,90};
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println(min);
    }
}
