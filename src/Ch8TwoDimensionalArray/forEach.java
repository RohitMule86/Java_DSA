package Ch8TwoDimensionalArray;

public class forEach {
    public static void main(String[] args) {
        int[] a = {4,7,2,8};
        for(int ele:a){
            System.out.print(ele+" ");
        }
        System.out.println();
        //1 2 3
        //4 5 6
        int[][] b = {{1,2,3},{4,5,6}};
        for(int[] ele: b){ //Each curly braces is an element itslef. Hence, we need to consider it as an array and for printing we need to consider datatype as an array in for each loop
            for(int x: ele){ //Now, it should be element. Here, ele is an array itself
                System.out.print(x+" ");
            }
            System.out.println();
        }

    }
}
