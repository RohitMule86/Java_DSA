package Ch11BasicSorting;

public class leetcode283MoveZeores {

    public void moveZeroes(int[] arr) {
        int noz = 0;
        int n = arr.length;
        for(int ele: arr){
            if(ele == 0) noz++;
        }
        for (int x = 0; x < noz; x++) { //noz passes required
            for (int i = 0; i < n-1-x; i++) {
                if (arr[i] == 0){
                    int temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,1,0,3,12};
        System.out.println();
    }
}
